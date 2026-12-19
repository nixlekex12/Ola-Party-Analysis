package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRadioChannelRes extends AndroidMessage<GetRadioChannelRes, Builder> {
    public static final ProtoAdapter<GetRadioChannelRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRadioChannelRes> CREATOR = null;
    public static final String DEFAULT_RID = "";
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String rid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    @WireField(adapter = "net.ihago.room.api.rrec.User#ADAPTER", tag = 4)
    public final User user;

    public static final class Builder extends Message.Builder<GetRadioChannelRes, Builder> {
        public Result result;
        public String rid;
        public String token;
        public User user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRadioChannelRes build() {
            return new GetRadioChannelRes(this.result, this.rid, this.token, this.user, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rid(String r1) {
            this.rid = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder user(User r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRadioChannelRes> r0 = ProtoAdapter.newMessageAdapter(GetRadioChannelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRadioChannelRes(Result r7, String r8, String r9, User r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRadioChannelRes(Result r2, String r3, String r4, User r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.rid = r3;
        this.token = r4;
        this.user = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRadioChannelRes) == true) goto L8;
        return false;
    L8:
        GetRadioChannelRes r6 = (GetRadioChannelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.rid, r6.rid) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        if (Internal.equals(this.user, r6.user) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.rid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        User r12 = this.user;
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
        r0.result = this.result;
        r0.rid = this.rid;
        r0.token = this.token;
        r0.user = this.user;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
