package com.example.demo.entity.user;

import com.example.demo.entity.base.BaseEntity;
import com.example.demo.enums.GoalStatus;
import com.example.demo.enums.GoalType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "financial_goals")
public class FinancialGoal extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @Column(precision = 19,scale = 2,nullable = false)
    private BigDecimal targetAmount;

    @Column(precision = 19,scale = 2,nullable = false)
    private BigDecimal amountSaved;

    @Column(name = "target_date")
    private LocalDate targetDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GoalType goalType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GoalStatus goalStatus;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private User user;

    @Version
    private Long version;

    protected FinancialGoal(){}

    public FinancialGoal(String title,
                         String description,
                         BigDecimal targetAmount,
                         LocalDate targetDate,
                         GoalType goalType,
                         User user) {
        this.user = Objects.requireNonNull(user,"User is required");
        this.goalType = Objects.requireNonNull(goalType, "Goal type is required");

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }

        if (targetAmount == null || targetAmount.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Target amount must be positive"
            );
        }
        this.title = title;
        this.description = description;
        this.targetAmount = targetAmount;
        this.amountSaved = BigDecimal.ZERO;
        this.targetDate = targetDate;
        this.goalStatus = GoalStatus.NOT_STARTED;
    }

    public Integer getId(){
        return id;
    }

    public User getUser() {
        return user;
    }

    public GoalStatus getGoalStatus() {
        return goalStatus;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public GoalType getGoalType() {
        return goalType;
    }

    public BigDecimal getAmountSaved() {
        return amountSaved;
    }

    public BigDecimal getTargetAmount() {
        return targetAmount;
    }

    public String getDescription() {
        return description;
    }

    public String getTitle() {
        return title;
    }

    public void updateGoalDetails(String title,
                                  String description,
                                  BigDecimal targetAmount,
                                  LocalDate targetDate,
                                  GoalType goalType){
        if(goalStatus == GoalStatus.CANCELLED){
            throw new IllegalStateException("Goal is cancelled");
        }
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Title is required");
        }
        if(targetAmount == null || targetAmount.signum() <= 0){
            throw new IllegalArgumentException("Target amount must be positive");
        }
        Objects.requireNonNull(goalType,"Goal Type is required");
        this.title = title;
        this.description = description;
        this.targetAmount = targetAmount;
        this.targetDate = targetDate;
        this.goalType = goalType;

        updateGoalStatus();
    }


    public void addSavings(BigDecimal amount){
        if(goalStatus == GoalStatus.CANCELLED){
            throw new IllegalStateException("Goal is cancelled");
        }

        if(amount == null || amount.signum() <= 0){
            throw new IllegalArgumentException("Amount must be positive");
        }

        this.amountSaved = this.amountSaved.add(amount);

        updateGoalStatus();
    }

    public void withdrawSavings(BigDecimal amount){
        if(goalStatus == GoalStatus.CANCELLED){
            throw new IllegalStateException("Goal is cancelled");
        }

        if(amount == null || amount.signum() <= 0){
            throw new IllegalArgumentException("Amount must be positive");
        }

        if(amount.compareTo(amountSaved) > 0){
            throw new IllegalArgumentException("Insufficient funds");
        }

        this.amountSaved = this.amountSaved.subtract(amount);

        updateGoalStatus();
    }

    public void cancelGoal(){
        this.goalStatus = GoalStatus.CANCELLED;
    }

    private void updateGoalStatus(){

        if(goalStatus == GoalStatus.CANCELLED){
            return;
        }

        if(amountSaved.compareTo(targetAmount) >= 0){
            this.goalStatus = GoalStatus.COMPLETED;
        }

        else if(amountSaved.signum() == 0){
            this.goalStatus = GoalStatus.NOT_STARTED;
        }

        else{
            this.goalStatus = GoalStatus.IN_PROGRESS;
        }
    }

    public BigDecimal getProgressPercentage(){
        return amountSaved
                .multiply(BigDecimal.valueOf(100))
                .divide(targetAmount,2, RoundingMode.HALF_UP);
    }

}
