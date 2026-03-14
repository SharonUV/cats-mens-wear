package cr.ufide.catsmenswear.entity;

import jakarta.validation.constraints.NotBlank;
import java.util.UUID;

public class Design {

    private String id = UUID.randomUUID().toString();

    @NotBlank(message = "El nombre del diseño es obligatorio")
    private String name;

    private String thumbnailUrl;

    private boolean active = true;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getThumbnailUrl() { return thumbnailUrl; }
    public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}