package repository;

import entity.Assurance;

import java.util.List;

public interface IAssurance {
   public  List<Assurance> getAssurance();

    List<Assurance> getAssuranceById();

    public void insertAssurance(Assurance assurance);
    public void deleteAssurance(int id);
    public Assurance getAssuranceById(int id);
    public void updateAssurance(Assurance assurance);
}
