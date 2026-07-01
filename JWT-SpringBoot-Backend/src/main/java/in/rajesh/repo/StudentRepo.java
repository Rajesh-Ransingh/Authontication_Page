package in.rajesh.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.rajesh.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer>{
	
	public Student findByEmail(String email);

}
