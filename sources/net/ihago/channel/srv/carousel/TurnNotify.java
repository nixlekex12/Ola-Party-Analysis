package net.ihago.channel.srv.carousel;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TurnNotify extends AndroidMessage<TurnNotify, Builder> {
    public static final ProtoAdapter<TurnNotify> ADAPTER = null;
    public static final Parcelable.Creator<TurnNotify> CREATOR = null;
    public static final Boolean DEFAULT_IS_AUTO_SHOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 11)
    public final UserInfo anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_auto_show;

    public static final class Builder extends Message.Builder<TurnNotify, Builder> {
        public UserInfo anchor;
        public boolean is_auto_show;

        public Builder() {
        }

        public Builder anchor(UserInfo r1) {
            this.anchor = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TurnNotify build() {
            return new TurnNotify(this.anchor, Boolean.valueOf(this.is_auto_show), super.buildUnknownFields());
        }

        public Builder is_auto_show(Boolean r1) {
            this.is_auto_show = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TurnNotify> r0 = ProtoAdapter.newMessageAdapter(TurnNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_AUTO_SHOW = Boolean.FALSE;
    }

    public TurnNotify(UserInfo r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TurnNotify(UserInfo r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.anchor = r2;
        this.is_auto_show = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TurnNotify) == true) goto L8;
        return false;
    L8:
        TurnNotify r6 = (TurnNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.anchor, r6.anchor) == false) goto L15;
        if (Internal.equals(this.is_auto_show, r6.is_auto_show) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.anchor;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_auto_show;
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
        r0.anchor = this.anchor;
        r0.is_auto_show = this.is_auto_show.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
