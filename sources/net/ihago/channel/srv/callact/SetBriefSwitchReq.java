package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetBriefSwitchReq extends AndroidMessage<SetBriefSwitchReq, Builder> {
    public static final ProtoAdapter<SetBriefSwitchReq> ADAPTER = null;
    public static final Parcelable.Creator<SetBriefSwitchReq> CREATOR = null;
    public static final Boolean DEFAULT_DISABLE_BRIEF_NOTIFY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean disable_brief_notify;

    public static final class Builder extends Message.Builder<SetBriefSwitchReq, Builder> {
        public boolean disable_brief_notify;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetBriefSwitchReq build() {
            return new SetBriefSwitchReq(Boolean.valueOf(this.disable_brief_notify), super.buildUnknownFields());
        }

        public Builder disable_brief_notify(Boolean r1) {
            this.disable_brief_notify = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetBriefSwitchReq> r0 = ProtoAdapter.newMessageAdapter(SetBriefSwitchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DISABLE_BRIEF_NOTIFY = Boolean.FALSE;
    }

    public SetBriefSwitchReq(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public SetBriefSwitchReq(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.disable_brief_notify = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetBriefSwitchReq) == true) goto L8;
        return false;
    L8:
        SetBriefSwitchReq r6 = (SetBriefSwitchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.disable_brief_notify, r6.disable_brief_notify) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.disable_brief_notify;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.disable_brief_notify = this.disable_brief_notify.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
