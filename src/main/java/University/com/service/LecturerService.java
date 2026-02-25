package University.com.service;

import University.com.model.Lecturer;
import University.com.repository.LecturerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LecturerService {

    private final LecturerRepository lecturerRepository;

    @Autowired
    public LecturerService(LecturerRepository lecturerRepository) {
        this.lecturerRepository = lecturerRepository;
    }

    public List<Lecturer> findAll() {
        return lecturerRepository.findAll();
    }

    public Optional<Lecturer> findById(Long id) {
        return lecturerRepository.findById(id);
    }

    public Lecturer save(Lecturer lecturer) {
        return lecturerRepository.save(lecturer);
    }

    public void deleteById(Long id) {
        lecturerRepository.deleteById(id);
    }
}

