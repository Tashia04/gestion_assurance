package repository.implement;

import entity.Assurance;
import repository.IAssurance;

import java.util.List;

public class AssuranceNoSqlRepository implements IAssurance {

    @Override
    public List<Assurance> getAssurance() {
        return List.of();
    }

    @Override
    public List<Assurance> getAssuranceById() {
        return List.of();
    }

    @Override
    public void insertAssurance(Assurance assurance) {

    }

    @Override
    public void deleteAssurance(int id) {

    }

    @Override
    public Assurance getAssuranceById(int id) {
        return null;
    }

    @Override
    public void updateAssurance(Assurance assurance) {

    }
}
