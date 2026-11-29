package org.example.property;

import org.example.property.PropertyValue;

import java.util.ArrayList;
import java.util.List;

/**
 * @author lwy
 * @date 2026/11/21 17:35
 **/
public class PropertyValues {
    private List<PropertyValue> propertyValueList = new ArrayList<>();


    public List<PropertyValue> getPropertyValueList() {
        return propertyValueList;
    }

    public void addPropertyValue(PropertyValue propertyValue) {
        propertyValueList.add(propertyValue);
    }

}
