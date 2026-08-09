package ir.maktabsharif.repository;

import ir.maktabsharif.model.basemodel.BaseModel;

import java.util.Optional;

//save(Entity) – persists a new entity
//findById(Class, id) – retrieves an entity
//update(Entity) – updates a detached or managed entity
//delete(Entity) – removes an entity
public interface GenericRepository <T extends BaseModel<ID>,ID extends Number>{
    ID save(T t);

    Optional<T> findById(ID id);

    Optional<T> update(T t);

    ID delete(ID id);
}
