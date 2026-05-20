package com.example.jparelationalexcercise.Service;

import com.example.jparelationalexcercise.Api.ApiException;
import com.example.jparelationalexcercise.Model.Address;
import com.example.jparelationalexcercise.Model.Teacher;
import com.example.jparelationalexcercise.Repository.AddressRepository;
import com.example.jparelationalexcercise.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;


    //BASIC CRUD
    public List<Address> getAllAddresses(){
        return addressRepository.findAll();
    }

    public void addAddress(Integer teacherId, Address address){
        Teacher teacher = checkTeacher(teacherId);
        address.setTeacher(teacher);
        addressRepository.save(address);
    }

    public void updateAddress(Integer id, Address address){
        Address oldAddress = checkAddress(id);

        oldAddress.setArea(address.getArea());
        oldAddress.setStreet(address.getStreet());
        oldAddress.setBuildingNumber(address.getBuildingNumber());

        addressRepository.save(oldAddress);
    }

    public void deleteAddress(Integer id) {
        Address address = checkAddress(id);

        Teacher teacher = address.getTeacher();
        teacher.setAddress(null);
        teacherRepository.save(teacher);
    }


    //HELPER METHODS
    private Teacher checkTeacher(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher == null) throw new ApiException("Teacher not found"); //check teacher

        return teacher;
    }

    private Address checkAddress(Integer id){
        Address address = addressRepository.findAddressById(id);
        if(address == null) throw new ApiException("Address profile not found"); //check address

        return address;
    }
}
