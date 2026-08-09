package ir.maktabsharif.service;

import ir.maktabsharif.model.basemodel.BaseModel;

import java.util.Optional;

public interface GenericService <T extends BaseModel<ID>,ID extends Number>{

    ID save(T t);

    Optional<T> update(T t);

    void delete(ID id);

    T findByID(ID id);
}
