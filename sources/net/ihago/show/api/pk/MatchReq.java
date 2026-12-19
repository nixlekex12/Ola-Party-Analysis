package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchReq extends AndroidMessage<MatchReq, Builder> {
    public static final ProtoAdapter<MatchReq> ADAPTER = null;
    public static final Parcelable.Creator<MatchReq> CREATOR = null;
    public static final String DEFAULT_ACTIVITY = "";
    public static final String DEFAULT_PUNISH = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String activity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String punish;

    public static final class Builder extends Message.Builder<MatchReq, Builder> {
        public String activity;
        public String punish;

        public Builder() {
        }

        public Builder activity(String r1) {
            this.activity = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchReq build() {
            return new MatchReq(this.activity, this.punish, super.buildUnknownFields());
        }

        public Builder punish(String r1) {
            this.punish = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MatchReq> r0 = ProtoAdapter.newMessageAdapter(MatchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MatchReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MatchReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.activity = r2;
        this.punish = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchReq) == true) goto L8;
        return false;
    L8:
        MatchReq r6 = (MatchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.activity, r6.activity) == false) goto L15;
        if (Internal.equals(this.punish, r6.punish) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.activity;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.punish;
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
        r0.activity = this.activity;
        r0.punish = this.punish;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
