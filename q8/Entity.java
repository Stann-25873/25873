package _25873.q8;

public class Entity {
    private long id;
    private String createdDate;
    private String updatedDate;

    public Entity(long id, String createdDate, String updatedDate) throws LibraryDataException {
        setId(id);
        setCreatedDate(createdDate);
        setUpdatedDate(updatedDate);
    }

    public long getId() { return id; }
    public void setId(long id) throws LibraryDataException { if (id <= 0) throw new LibraryDataException("id must be > 0"); this.id = id; }

    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) throws LibraryDataException { if (createdDate == null || createdDate.trim().isEmpty()) throw new LibraryDataException("createdDate must not be empty"); this.createdDate = createdDate.trim(); }

    public String getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(String updatedDate) throws LibraryDataException { if (updatedDate == null || updatedDate.trim().isEmpty()) throw new LibraryDataException("updatedDate must not be empty"); this.updatedDate = updatedDate.trim(); }
}
