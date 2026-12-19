package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LiveRecoverReq extends AndroidMessage<LiveRecoverReq, Builder> {
    public static final ProtoAdapter<LiveRecoverReq> ADAPTER = null;
    public static final Parcelable.Creator<LiveRecoverReq> CREATOR = null;
    public static final String DEFAULT_OPR_USER = "";
    public static final String DEFAULT_REASON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String opr_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uid;

    public static final class Builder extends Message.Builder<LiveRecoverReq, Builder> {
        public String opr_user;
        public String reason;
        public List<Long> uid;

        public Builder() {
            this.uid = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LiveRecoverReq build() {
            return new LiveRecoverReq(this.uid, this.opr_user, this.reason, super.buildUnknownFields());
        }

        public Builder opr_user(String r1) {
            this.opr_user = r1;
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder uid(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LiveRecoverReq> r0 = ProtoAdapter.newMessageAdapter(LiveRecoverReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public LiveRecoverReq(List<Long> r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public LiveRecoverReq(List<Long> r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = Internal.immutableCopyOf("uid", r2);
        this.opr_user = r3;
        this.reason = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LiveRecoverReq) == true) goto L8;
        return false;
    L8:
        LiveRecoverReq r6 = (LiveRecoverReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.uid.equals(r6.uid) == false) goto L17;
        if (Internal.equals(this.opr_user, r6.opr_user) == false) goto L17;
        if (Internal.equals(this.reason, r6.reason) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.uid.hashCode()) * 37;
        String r2 = this.opr_user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.reason;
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
        r0.uid = Internal.copyOf(this.uid);
        r0.opr_user = this.opr_user;
        r0.reason = this.reason;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
