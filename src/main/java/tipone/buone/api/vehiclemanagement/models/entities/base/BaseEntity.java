package tipone.buone.api.vehiclemanagement.models.entities.base;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@MappedSuperclass
@Data
public abstract class BaseEntity {
    @Id
    @Column(name = "id", updatable = false, columnDefinition = "VARCHAR(60)", nullable = false)
    private String id;

    @CreationTimestamp
    @Column(name = "create_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "update_at", nullable = false)
    private LocalDateTime updateAt;

    protected abstract String getPrefixId();

    @PrePersist
    protected void generatedUUIDWithPrefix(){
        if (this.id == null){
            this.id = UUIDWithPrefix.generatedUUIDWithPrefix(getPrefixId());
        }
    }
}
