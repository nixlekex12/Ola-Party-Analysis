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
public final class MicThunderMsg extends AndroidMessage<MicThunderMsg, Builder> {
    public static final ProtoAdapter<MicThunderMsg> ADAPTER = null;
    public static final Parcelable.Creator<MicThunderMsg> CREATOR = null;
    public static final Boolean DEFAULT_IS_STAND_UP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_stand_up;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> mics;

    @WireField(adapter = "net.ihago.money.api.throwthunder.ThunderMsg#ADAPTER", tag = 2)
    public final ThunderMsg thunder;

    public static final class Builder extends Message.Builder<MicThunderMsg, Builder> {
        public boolean is_stand_up;
        public List<Long> mics;
        public ThunderMsg thunder;

        public Builder() {
            this.mics = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MicThunderMsg build() {
            return new MicThunderMsg(this.mics, this.thunder, Boolean.valueOf(this.is_stand_up), super.buildUnknownFields());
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

        public Builder thunder(ThunderMsg r1) {
            this.thunder = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MicThunderMsg> r0 = ProtoAdapter.newMessageAdapter(MicThunderMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_STAND_UP = Boolean.FALSE;
    }

    public MicThunderMsg(List<Long> r2, ThunderMsg r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public MicThunderMsg(List<Long> r2, ThunderMsg r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.mics = Internal.immutableCopyOf("mics", r2);
        this.thunder = r3;
        this.is_stand_up = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MicThunderMsg) == true) goto L8;
        return false;
    L8:
        MicThunderMsg r6 = (MicThunderMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.mics.equals(r6.mics) == false) goto L17;
        if (Internal.equals(this.thunder, r6.thunder) == false) goto L17;
        if (Internal.equals(this.is_stand_up, r6.is_stand_up) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.mics.hashCode()) * 37;
        ThunderMsg r2 = this.thunder;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_stand_up;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.mics = Internal.copyOf(this.mics);
        r0.thunder = this.thunder;
        r0.is_stand_up = this.is_stand_up.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
