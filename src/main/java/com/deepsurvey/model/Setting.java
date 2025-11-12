package com.deepsurvey.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "setting") // 👈 adiciona o nome da tabela explicitamente
public class Setting {

    @Id
    @Column(name = "setting_key") // 👈 evita conflito com palavra reservada
    private String key;

    @Column(name = "setting_value") // 👈 nome mais descritivo e seguro
    private String value;

    public Setting() {}

    public Setting(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() { return key; }

    public void setKey(String key) { this.key = key; }

    public String getValue() { return value; }

    public void setValue(String value) { this.value = value; }
}