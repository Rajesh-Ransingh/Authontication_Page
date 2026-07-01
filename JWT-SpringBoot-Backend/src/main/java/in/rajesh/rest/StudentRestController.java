package in.rajesh.rest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.rajesh.entity.Student;
import in.rajesh.service.JWTService;
import in.rajesh.service.StudentService;

@RestController
@RequestMapping("/api")
public class StudentRestController {
   
	@Autowired
	public StudentService studentService;
	
	@Autowired
	public JWTService jwtService;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@GetMapping("/dashboard")
	public String dashBoard() {
		return "Core JAVA + Spring Boot + JRTP";
	}
	
	@PostMapping("/register")
	public ResponseEntity<Student> register( @RequestBody Student student){
		
	  Student savedStudent = studentService.saveStudent(student);
	  
	  return new ResponseEntity<>(savedStudent,HttpStatus.CREATED);
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody Student student){
		 UsernamePasswordAuthenticationToken authenticationToken = 
				 new UsernamePasswordAuthenticationToken(student.getEmail(), student.getPwd());
		 try {
			 Authentication authentication = authManager.authenticate(authenticationToken);
			 if(authentication.isAuthenticated()) {
			 String token =	 jwtService.generateToken(student.getEmail());
				 return new ResponseEntity<>(token, HttpStatus.OK);
			 }
		 }catch (Exception e) {
			e.printStackTrace();
		}
		 return new ResponseEntity<String>("invalid derdiential", HttpStatus.BAD_REQUEST);
	}
	
}
