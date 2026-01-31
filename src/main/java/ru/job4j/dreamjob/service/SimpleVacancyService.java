package ru.job4j.dreamjob.service;

import org.springframework.stereotype.Service;
import ru.job4j.dreamjob.model.Vacancy;
import ru.job4j.dreamjob.repository.MemoryVacancyRepository;
import ru.job4j.dreamjob.repository.VacancyReporsitory;
import java.util.Collection;
import java.util.Optional;

@Service
public class SimpleVacancyService implements VacancyService{

    //private static final SimpleVacancyService INSTANCE = new SimpleVacancyService();

    //private final VacancyReporsitory vacancyReporsitory = MemoryVacancyRepository.getInstance();

    private final VacancyReporsitory vacancyReporsitory;

    private SimpleVacancyService(VacancyReporsitory vacancyReporsitory) {
        this.vacancyReporsitory = vacancyReporsitory;;
    }

    /*public static SimpleVacancyService getInstance() {
        return INSTANCE;
    }*/

    @Override
    public Vacancy save(Vacancy vacancy) {
        return vacancyReporsitory.save(vacancy);
    }

    @Override
    public boolean deleteById(int id) {
        return vacancyReporsitory.deleteById(id);
    }

    @Override
    public boolean update(Vacancy vacancy) {
        return vacancyReporsitory.update(vacancy);
    }

    @Override
    public Optional<Vacancy> findById(int id) {
        return vacancyReporsitory.findById(id);
    }

    @Override
    public Collection<Vacancy> findAll() {
        return vacancyReporsitory.findAll();
    }
}
