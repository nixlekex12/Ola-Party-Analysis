package net.ihago.base.api.thirdpartyuserprofile;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UpdateTPReq extends AndroidMessage<UpdateTPReq, Builder> {
    public static final ProtoAdapter<UpdateTPReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateTPReq> CREATOR = null;
    public static final String DEFAULT_AVATAR_URL = "";
    public static final String DEFAULT_NICKNAME = "";
    public static final String DEFAULT_OPEN_ID = "";
    public static final Integer DEFAULT_OPEN_SOURCE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String nickname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String open_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer open_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UpdateTPReq, Builder> {
        public String avatar_url;
        public String nickname;
        public String open_id;
        public int open_source;
        public long uid;

        public Builder() {
        }

        public Builder avatar_url(String r1) {
            this.avatar_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateTPReq build() {
            return new UpdateTPReq(Long.valueOf(this.uid), this.open_id, Integer.valueOf(this.open_source), this.avatar_url, this.nickname, super.buildUnknownFields());
        }

        public Builder nickname(String r1) {
            this.nickname = r1;
            return this;
        }

        public Builder open_id(String r1) {
            this.open_id = r1;
            return this;
        }

        public Builder open_source(Integer r1) {
            this.open_source = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateTPReq> r0 = ProtoAdapter.newMessageAdapter(UpdateTPReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_OPEN_SOURCE = 0;
    }

    public UpdateTPReq(Long r8, String r9, Integer r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UpdateTPReq(Long r2, String r3, Integer r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.open_id = r3;
        this.open_source = r4;
        this.avatar_url = r5;
        this.nickname = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateTPReq) == true) goto L8;
        return false;
    L8:
        UpdateTPReq r6 = (UpdateTPReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.open_id, r6.open_id) == false) goto L21;
        if (Internal.equals(this.open_source, r6.open_source) == false) goto L21;
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L21;
        if (Internal.equals(this.nickname, r6.nickname) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.open_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.open_source;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.nickname;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.open_id = this.open_id;
        r0.open_source = this.open_source.intValue();
        r0.avatar_url = this.avatar_url;
        r0.nickname = this.nickname;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
