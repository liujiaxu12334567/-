package com.project;

import java.util.Random;

public class FitnessPlan {
    private int planId;          // 计划ID（主关键字）
    private String planName;      // 计划名称
    private String target;        // 健身目标
    private int duration;        // 持续时间（天）
    private int difficulty;      // 难度等级（1-5）
    private String description;   // 计划描述

    public FitnessPlan() {}

    public FitnessPlan(int planId, String planName, String target, int duration, int difficulty, String description) {
        this.planId = planId;
        this.planName = planName;
        this.target = target;
        this.duration = duration;
        this.difficulty = difficulty;
        this.description = description;
    }

    // 随机生成健身计划数据
    public static FitnessPlan random(Random rnd) {
        String[] planNames = {"减脂计划", "增肌计划", "塑形计划", "体能提升", "康复训练", "力量训练", "有氧运动", "瑜伽计划"};
        String[] targets = {"减脂", "增肌", "塑形", "体能", "康复", "力量", "柔韧性", "耐力"};
        String[] descriptions = {"适合初学者的基础训练", "中级强度的综合训练", "高级专业训练方案", "家庭健身计划", "健身房专业指导"};
        
        return new FitnessPlan(
            rnd.nextInt(9000) + 1000,  // 1000-9999
            planNames[rnd.nextInt(planNames.length)],
            targets[rnd.nextInt(targets.length)],
            rnd.nextInt(90) + 7,      // 7-96天
            rnd.nextInt(5) + 1,        // 1-5级
            descriptions[rnd.nextInt(descriptions.length)]
        );
    }

    // Getter和Setter方法
    public int getPlanId() { return planId; }
    public void setPlanId(int planId) { this.planId = planId; }
    
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
    
    public String getTarget() { return target; }
    public void setTarget(String target) { this.target = target; }
    
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    
    public int getDifficulty() { return difficulty; }
    public void setDifficulty(int difficulty) { this.difficulty = difficulty; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return String.format("FitnessPlan{planId=%d, planName='%s', target='%s', duration=%d天, difficulty=%d, description='%s'}",
                planId, planName, target, duration, difficulty, description);
    }
}