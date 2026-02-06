package Dorm.service;

import Dorm.entity.Building;
import java.util.List;

public interface BuildingService
{
    public List<Building> list();
    public List<Building> search(String key, String value);
    public void add(Building building);
    public void update(Building building);
    public void delete(Integer id);
}
