package ma.fsdm.yourmarketbe.dto;

import ma.fsdm.yourmarketbe.entity.Category;

public class CategoryDto {
    private int id;
    private String name;

    public static CategoryDto categoryToCategoryDto(Category category){
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(category.getId());
        categoryDto.setName(category.getName());
        return categoryDto;

    }

    public CategoryDto() {
    }

    public CategoryDto(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
