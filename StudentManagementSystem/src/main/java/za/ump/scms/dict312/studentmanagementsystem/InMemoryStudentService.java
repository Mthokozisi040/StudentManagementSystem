/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ump.scms.dict312.studentmanagementsystem;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 *
 * This is a concrete implementation of the student service interface that 
 * store data in memory.
 * This beam is applicationScop, meaning that the single interface pf the class
 * will be created for the entire duration of the application and shared across all 
 * requests and users.
 */
@ApplicationScoped
public class InMemoryStudentService implements StudentService{
    
    private final Map<Long, Student> studentStore = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);
    
    public InMemoryStudentService(){
        //Prepopulates the student with some Dummy DAta
        addStudent("Mthokozisi Gift", "Mbuyane", "mbuyanemthokozisi@gmail.com");
        addStudent("Makhosi", "Thabethe", "makhosithabethe@gmail.com");
        addStudent("Charles", "Gama", "charlesgama@gmail.com");
        
    }
    private void addStudent(String firstname, String lastname, String emailAddress){
        long id = idGenerator.incrementAndGet();
        studentStore.put(id, new Student(id, firstname, lastname, emailAddress));
    }
    
    @Override
    public Optional<Student> findStudentById(Long id){
        System.out.println("In Memory Student Service: FInding Student with ID" + id);
        return Optional.ofNullable(studentStore.get(id));
    }
    
    @Override
    public List<Student> getAllStudents(){
        System.out.println("In Memory Student Service: Fetching all Students.");
        return new ArrayList<>(studentStore.values());
    }
}
