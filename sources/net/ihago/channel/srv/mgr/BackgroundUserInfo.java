package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BackgroundUserInfo extends AndroidMessage<BackgroundUserInfo, Builder> {
    public static final ProtoAdapter<BackgroundUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<BackgroundUserInfo> CREATOR = null;
    public static final String DEFAULT_FRAME_AVATAR = "";
    public static final String DEFAULT_FRAME_NICK = "";
    public static final String DEFAULT_SOURCE = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String frame_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String frame_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<BackgroundUserInfo, Builder> {
        public String frame_avatar;
        public String frame_nick;
        public String source;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BackgroundUserInfo build() {
            return new BackgroundUserInfo(Long.valueOf(this.uid), this.source, this.frame_avatar, this.frame_nick, super.buildUnknownFields());
        }

        public Builder frame_avatar(String r1) {
            this.frame_avatar = r1;
            return this;
        }

        public Builder frame_nick(String r1) {
            this.frame_nick = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BackgroundUserInfo> r0 = ProtoAdapter.newMessageAdapter(BackgroundUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public BackgroundUserInfo(Long r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BackgroundUserInfo(Long r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.source = r3;
        this.frame_avatar = r4;
        this.frame_nick = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BackgroundUserInfo) == true) goto L8;
        return false;
    L8:
        BackgroundUserInfo r6 = (BackgroundUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.source, r6.source) == false) goto L19;
        if (Internal.equals(this.frame_avatar, r6.frame_avatar) == false) goto L19;
        if (Internal.equals(this.frame_nick, r6.frame_nick) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.source;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.frame_avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.frame_nick;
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
        r0.uid = this.uid.longValue();
        r0.source = this.source;
        r0.frame_avatar = this.frame_avatar;
        r0.frame_nick = this.frame_nick;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
