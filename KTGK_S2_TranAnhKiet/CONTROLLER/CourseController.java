@Controller
public class CourseController {

    @Autowired
    private CourseRepository courseRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private EnrollmentRepository enrollRepo;

    // ADMIN CRUD
    @GetMapping("/admin/courses")
    public String list(Model model) {
        model.addAttribute("courses", courseRepo.findAll());
        return "admin/list";
    }

    @PostMapping("/admin/courses")
    public String create(Course c) {
        courseRepo.save(c);
        return "redirect:/admin/courses";
    }

    @GetMapping("/admin/delete/{id}")
    public String delete(@PathVariable Long id) {
        courseRepo.deleteById(id);
        return "redirect:/admin/courses";
    }

    // ENROLL
    @PostMapping("/enroll/{id}")
    public String enroll(@PathVariable Long id, Principal p) {
        Student s = studentRepo.findByUsername(p.getName());
        Course c = courseRepo.findById(id).get();

        Enrollment e = new Enrollment();
        e.setStudent(s);
        e.setCourse(c);
        e.setEnrollDate(LocalDateTime.now());

        enrollRepo.save(e);

        return "redirect:/home";
    }

    // MY COURSE
    @GetMapping("/my-courses")
    public String myCourses(Model model, Principal p) {
        Student s = studentRepo.findByUsername(p.getName());
        model.addAttribute("list", enrollRepo.findByStudent(s));
        return "my-courses";
    }
}