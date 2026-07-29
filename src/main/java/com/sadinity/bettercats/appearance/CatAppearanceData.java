package com.sadinity.bettercats.appearance;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Identifier;

public class CatAppearanceData {

    private Identifier coat;
    private Identifier eyeColor;
    private Identifier eyeShape;
    private Identifier tail;
    private Identifier ears;
    private Identifier snout;
    private Identifier fur;

    public void writeNbt(NbtCompound nbt) {
        if (coat != null) {
            nbt.putString("Coat", coat.toString());
        }

        if (eyeColor != null) {
            nbt.putString("EyeColor", eyeColor.toString());
        }

        if (eyeShape != null) {
            nbt.putString("EyeShape", eyeShape.toString());
        }

        if (tail != null) {
            nbt.putString("Tail", tail.toString());
        }

        if (ears != null) {
            nbt.putString("Ears", ears.toString());
        }

        if (snout != null) {
            nbt.putString("Snout", snout.toString());
        }

        if (fur != null) {
            nbt.putString("Fur", fur.toString());
        }
    }

    public void readNbt(NbtCompound nbt) {
        if (nbt.contains("Coat")) {
            coat = new Identifier(nbt.getString("Coat"));
        }

        if (nbt.contains("EyeColor")) {
            eyeColor = new Identifier(nbt.getString("EyeColor"));
        }

        if (nbt.contains("EyeShape")) {
            eyeShape = new Identifier(nbt.getString("EyeShape"));
        }

        if (nbt.contains("Tail")) {
            tail = new Identifier(nbt.getString("Tail"));
        }

        if (nbt.contains("Ears")) {
            ears = new Identifier(nbt.getString("Ears"));
        }

        if (nbt.contains("Snout")) {
            snout = new Identifier(nbt.getString("Snout"));
        }

        if (nbt.contains("Fur")) {
            fur = new Identifier(nbt.getString("Fur"));
        }
    }

    public Identifier getCoat() {
        return coat;
    }

    public void setCoat(Identifier coat) {
        this.coat = coat;
    }

    public Identifier getEyeColor() {
        return eyeColor;
    }

    public void setEyeColor(Identifier eyeColor) {
        this.eyeColor = eyeColor;
    }

    public Identifier getEyeShape() {
        return eyeShape;
    }

    public void setEyeShape(Identifier eyeShape) {
        this.eyeShape = eyeShape;
    }

    public Identifier getTail() {
        return tail;
    }

    public void setTail(Identifier tail) {
        this.tail = tail;
    }

    public Identifier getEars() {
        return ears;
    }

    public void setEars(Identifier ears) {
        this.ears = ears;
    }

    public Identifier getSnout() {
        return snout;
    }

    public void setSnout(Identifier snout) {
        this.snout = snout;
    }

    public Identifier getFur() {
        return fur;
    }

    public void setFur(Identifier fur) {
        this.fur = fur;
    }
}