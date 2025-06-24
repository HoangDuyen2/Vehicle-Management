package tipone.buone.api.vehiclemanagement.models.entities.base;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import tipone.buone.api.vehiclemanagement.common.constants.PrefixEntityConstant;

import java.time.LocalDateTime;
import java.util.UUID;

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

    public static String generatedUUIDWithPrefix(String prefix){
        return prefix + UUID.randomUUID();
    }

    @PrePersist
    protected void setGeneratedIdIfAbsent(){
        if (this.id == null){
            this.id = generatedUUIDWithPrefix(PrefixEntityConstant.getPrefix(this.getClass()));
        }
    }
}
