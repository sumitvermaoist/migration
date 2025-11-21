package gov.upsc.post.migration.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name = "HRAM_FULCOM")
@Entity(name = "CDHramFulcomEntity")
public class CDHramFulcomEntity {

    @Id
    @Column(name = "id")
    private long id;

    @Column(name = "account_no")
    private String accountNo;

    @Column(name = "api_status")
    private String apiFetchStatus;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getApiFetchStatus() {
        return apiFetchStatus;
    }

    public void setApiFetchStatus(String apiFetchStatus) {
        this.apiFetchStatus = apiFetchStatus;
    }

    @Override
    public String toString() {
        return "CDHramFulcomEntity{" +
                "id=" + id +
                ", accountNo='" + accountNo + '\'' +
                ", apiFetchStatus='" + apiFetchStatus + '\'' +
                '}';
    }
}
