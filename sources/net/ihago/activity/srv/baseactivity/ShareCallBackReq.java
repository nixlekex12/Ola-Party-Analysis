package net.ihago.activity.srv.baseactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ShareCallBackReq extends AndroidMessage<ShareCallBackReq, Builder> {
    public static final ProtoAdapter<ShareCallBackReq> ADAPTER = null;
    public static final Parcelable.Creator<ShareCallBackReq> CREATOR = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> paramMaps;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final class Builder extends Message.Builder<ShareCallBackReq, Builder> {
        public Map<String, String> paramMaps;
        public int type;
        public long uid;
        public String url;

        public Builder() {
            this.paramMaps = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ShareCallBackReq build() {
            return new ShareCallBackReq(Long.valueOf(this.uid), this.url, Integer.valueOf(this.type), this.paramMaps, super.buildUnknownFields());
        }

        public Builder paramMaps(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.paramMaps = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ShareCallBackReq> r0 = ProtoAdapter.newMessageAdapter(ShareCallBackReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TYPE = 0;
    }

    public ShareCallBackReq(Long r7, String r8, Integer r9, Map<String, String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ShareCallBackReq(Long r2, String r3, Integer r4, Map<String, String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.url = r3;
        this.type = r4;
        this.paramMaps = Internal.immutableCopyOf("paramMaps", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShareCallBackReq) == true) goto L8;
        return false;
    L8:
        ShareCallBackReq r6 = (ShareCallBackReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.url, r6.url) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (this.paramMaps.equals(r6.paramMaps) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.type;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.paramMaps.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.url = this.url;
        r0.type = this.type.intValue();
        r0.paramMaps = Internal.copyOf(this.paramMaps);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
