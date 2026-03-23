@Controller
public class AuthController {

    @Autowired
    private StudentRepository studentRepo;

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(Student s) {
        studentRepo.save(s);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}