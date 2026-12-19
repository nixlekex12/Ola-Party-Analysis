package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelInfo extends AndroidMessage<ChannelInfo, Builder> {
    public static final ProtoAdapter<ChannelInfo> ADAPTER = null;
    public static final Parcelable.Creator<ChannelInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_ONLINES = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_VCID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long onlines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String vcid;

    public static final class Builder extends Message.Builder<ChannelInfo, Builder> {
        public String avatar;
        public String cid;
        public String name;
        public long onlines;
        public int status;
        public String vcid;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelInfo build() {
            return new ChannelInfo(this.cid, this.vcid, this.name, this.avatar, Long.valueOf(this.onlines), Integer.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder onlines(Long r3) {
            this.onlines = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder vcid(String r1) {
            this.vcid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelInfo> r0 = ProtoAdapter.newMessageAdapter(ChannelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINES = 0L;
        DEFAULT_STATUS = 0;
    }

    public ChannelInfo(String r9, String r10, String r11, String r12, Long r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ChannelInfo(String r2, String r3, String r4, String r5, Long r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.vcid = r3;
        this.name = r4;
        this.avatar = r5;
        this.onlines = r6;
        this.status = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelInfo) == true) goto L8;
        return false;
    L8:
        ChannelInfo r6 = (ChannelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.vcid, r6.vcid) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L23;
        if (Internal.equals(this.status, r6.status) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.vcid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.onlines;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.status;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.vcid = this.vcid;
        r0.name = this.name;
        r0.avatar = this.avatar;
        r0.onlines = this.onlines.longValue();
        r0.status = this.status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
