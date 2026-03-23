@Controller
public class HomeController {

    @Autowired
    private CourseService service;

    @GetMapping("/home")
    public String home(Model model,
                       @RequestParam(defaultValue = "0") int page) {

        model.addAttribute("courses", service.getAll(page));
        return "home";
    }
}