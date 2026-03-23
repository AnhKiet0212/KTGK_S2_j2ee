@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    public Page<Course> getAll(int page) {
        return repo.findAll(PageRequest.of(page, 5));
    }

    public Page<Course> search(String keyword, int page) {
        return repo.findByNameContaining(keyword, PageRequest.of(page, 5));
    }
}