package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WheatInfo extends AndroidMessage<WheatInfo, Builder> {
    public static final ProtoAdapter<WheatInfo> ADAPTER = null;
    public static final Parcelable.Creator<WheatInfo> CREATOR = null;
    public static final Integer DEFAULT_CHANGE_DIRECTION = null;
    public static final Integer DEFAULT_CHANGE_TYPE = null;
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_IS_ROLL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer change_direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer change_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> colors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_roll;

    public static final class Builder extends Message.Builder<WheatInfo, Builder> {
        public int change_direction;
        public int change_type;
        public List<String> colors;
        public long id;
        public boolean is_roll;

        public Builder() {
            this.colors = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WheatInfo build() {
            return new WheatInfo(Long.valueOf(this.id), Integer.valueOf(this.change_type), Integer.valueOf(this.change_direction), this.colors, Boolean.valueOf(this.is_roll), super.buildUnknownFields());
        }

        public Builder change_direction(Integer r1) {
            this.change_direction = r1.intValue();
            return this;
        }

        public Builder change_type(Integer r1) {
            this.change_type = r1.intValue();
            return this;
        }

        public Builder colors(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.colors = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder is_roll(Boolean r1) {
            this.is_roll = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<WheatInfo> r0 = ProtoAdapter.newMessageAdapter(WheatInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_CHANGE_TYPE = 0;
        DEFAULT_CHANGE_DIRECTION = 0;
        DEFAULT_IS_ROLL = Boolean.FALSE;
    }

    public WheatInfo(Long r8, Integer r9, Integer r10, List<String> r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public WheatInfo(Long r2, Integer r3, Integer r4, List<String> r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.id = r2;
        this.change_type = r3;
        this.change_direction = r4;
        this.colors = Internal.immutableCopyOf("colors", r5);
        this.is_roll = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WheatInfo) == true) goto L8;
        return false;
    L8:
        WheatInfo r6 = (WheatInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L21;
        if (Internal.equals(this.change_type, r6.change_type) == false) goto L21;
        if (Internal.equals(this.change_direction, r6.change_direction) == false) goto L21;
        if (this.colors.equals(r6.colors) == false) goto L21;
        if (Internal.equals(this.is_roll, r6.is_roll) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.change_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.change_direction;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.colors.hashCode()) * 37;
        Boolean r12 = this.is_roll;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.change_type = this.change_type.intValue();
        r0.change_direction = this.change_direction.intValue();
        r0.colors = Internal.copyOf(this.colors);
        r0.is_roll = this.is_roll.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
