package net.ihago.money.api.throwthunder;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StartGameReq extends AndroidMessage<StartGameReq, Builder> {
    public static final ProtoAdapter<StartGameReq> ADAPTER = null;
    public static final Parcelable.Creator<StartGameReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_FIRST = null;
    public static final Boolean DEFAULT_IS_STAND_UP = null;
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_first;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_stand_up;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> mics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer plugin_type;

    public static final class Builder extends Message.Builder<StartGameReq, Builder> {
        public String cid;
        public boolean is_first;
        public boolean is_stand_up;
        public List<Long> mics;
        public int plugin_type;

        public Builder() {
            this.mics = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StartGameReq build() {
            return new StartGameReq(this.cid, this.mics, Boolean.valueOf(this.is_stand_up), Boolean.valueOf(this.is_first), Integer.valueOf(this.plugin_type), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_first(Boolean r1) {
            this.is_first = r1.booleanValue();
            return this;
        }

        public Builder is_stand_up(Boolean r1) {
            this.is_stand_up = r1.booleanValue();
            return this;
        }

        public Builder mics(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.mics = r1;
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<StartGameReq> r0 = ProtoAdapter.newMessageAdapter(StartGameReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_STAND_UP = r1;
        DEFAULT_IS_FIRST = r1;
        DEFAULT_PLUGIN_TYPE = 0;
    }

    public StartGameReq(String r8, List<Long> r9, Boolean r10, Boolean r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public StartGameReq(String r2, List<Long> r3, Boolean r4, Boolean r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.mics = Internal.immutableCopyOf("mics", r3);
        this.is_stand_up = r4;
        this.is_first = r5;
        this.plugin_type = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StartGameReq) == true) goto L8;
        return false;
    L8:
        StartGameReq r6 = (StartGameReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (this.mics.equals(r6.mics) == false) goto L21;
        if (Internal.equals(this.is_stand_up, r6.is_stand_up) == false) goto L21;
        if (Internal.equals(this.is_first, r6.is_first) == false) goto L21;
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.mics.hashCode()) * 37;
        Boolean r6 = this.is_stand_up;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_first;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.plugin_type;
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
        r0.cid = this.cid;
        r0.mics = Internal.copyOf(this.mics);
        r0.is_stand_up = this.is_stand_up.booleanValue();
        r0.is_first = this.is_first.booleanValue();
        r0.plugin_type = this.plugin_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
