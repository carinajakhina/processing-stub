package com.example.processingstub.model;

import java.util.List;

public class AccountCheckResponse {
    private String account;
    private boolean vipClient;
    private boolean blocked;
    private String inn;
    private List<Debt> debt;

    public String getAccount() { return account; }
    public void setAccount(String account) { this.account = account; }
    public boolean isVipClient() { return vipClient; }
    public void setVipClient(boolean vipClient) { this.vipClient = vipClient; }
    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }
    public String getInn() { return inn; }
    public void setInn(String inn) { this.inn = inn; }
    public List<Debt> getDebt() { return debt; }
    public void setDebt(List<Debt> debt) { this.debt = debt; }
}