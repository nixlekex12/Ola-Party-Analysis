package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CalculatorConfig extends AndroidMessage<CalculatorConfig, Builder> {
    public static final ProtoAdapter<CalculatorConfig> ADAPTER = null;
    public static final Parcelable.Creator<CalculatorConfig> CREATOR = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.calculator.SpecialEffect#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Map<Integer, SpecialEffect> effects;

    @WireField(adapter = "net.ihago.room.api.calculator.Egg#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Map<Integer, Egg> eggs;

    @WireField(adapter = "net.ihago.room.api.calculator.HatSpecialEffect#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Map<Integer, HatSpecialEffect> hatEffects;

    @WireField(adapter = "net.ihago.room.api.calculator.HatCharmLevel#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Map<Integer, HatCharmLevel> hatLevels;

    @WireField(adapter = "net.ihago.room.api.calculator.CharmLevel#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Map<Integer, CharmLevel> levels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String version;

    public static final class Builder extends Message.Builder<CalculatorConfig, Builder> {
        public Map<Integer, SpecialEffect> effects;
        public Map<Integer, Egg> eggs;
        public Map<Integer, HatSpecialEffect> hatEffects;
        public Map<Integer, HatCharmLevel> hatLevels;
        public Map<Integer, CharmLevel> levels;
        public String version;

        public Builder() {
            this.effects = Internal.newMutableMap();
            this.levels = Internal.newMutableMap();
            this.eggs = Internal.newMutableMap();
            this.hatLevels = Internal.newMutableMap();
            this.hatEffects = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CalculatorConfig build() {
            return new CalculatorConfig(this.version, this.effects, this.levels, this.eggs, this.hatLevels, this.hatEffects, super.buildUnknownFields());
        }

        public Builder effects(Map<Integer, SpecialEffect> r1) {
            Internal.checkElementsNotNull(r1);
            this.effects = r1;
            return this;
        }

        public Builder eggs(Map<Integer, Egg> r1) {
            Internal.checkElementsNotNull(r1);
            this.eggs = r1;
            return this;
        }

        public Builder hatEffects(Map<Integer, HatSpecialEffect> r1) {
            Internal.checkElementsNotNull(r1);
            this.hatEffects = r1;
            return this;
        }

        public Builder hatLevels(Map<Integer, HatCharmLevel> r1) {
            Internal.checkElementsNotNull(r1);
            this.hatLevels = r1;
            return this;
        }

        public Builder levels(Map<Integer, CharmLevel> r1) {
            Internal.checkElementsNotNull(r1);
            this.levels = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CalculatorConfig> r0 = ProtoAdapter.newMessageAdapter(CalculatorConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CalculatorConfig(String r9, Map<Integer, SpecialEffect> r10, Map<Integer, CharmLevel> r11, Map<Integer, Egg> r12, Map<Integer, HatCharmLevel> r13, Map<Integer, HatSpecialEffect> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public CalculatorConfig(String r2, Map<Integer, SpecialEffect> r3, Map<Integer, CharmLevel> r4, Map<Integer, Egg> r5, Map<Integer, HatCharmLevel> r6, Map<Integer, HatSpecialEffect> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.version = r2;
        this.effects = Internal.immutableCopyOf("effects", r3);
        this.levels = Internal.immutableCopyOf("levels", r4);
        this.eggs = Internal.immutableCopyOf("eggs", r5);
        this.hatLevels = Internal.immutableCopyOf("hatLevels", r6);
        this.hatEffects = Internal.immutableCopyOf("hatEffects", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CalculatorConfig) == true) goto L8;
        return false;
    L8:
        CalculatorConfig r6 = (CalculatorConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        if (this.effects.equals(r6.effects) == false) goto L23;
        if (this.levels.equals(r6.levels) == false) goto L23;
        if (this.eggs.equals(r6.eggs) == false) goto L23;
        if (this.hatLevels.equals(r6.hatLevels) == false) goto L23;
        if (this.hatEffects.equals(r6.hatEffects) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.version;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((((((((r1 + r3) * 37) + this.effects.hashCode()) * 37) + this.levels.hashCode()) * 37) + this.eggs.hashCode()) * 37) + this.hatLevels.hashCode()) * 37) + this.hatEffects.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.version = this.version;
        r0.effects = Internal.copyOf(this.effects);
        r0.levels = Internal.copyOf(this.levels);
        r0.eggs = Internal.copyOf(this.eggs);
        r0.hatLevels = Internal.copyOf(this.hatLevels);
        r0.hatEffects = Internal.copyOf(this.hatEffects);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
