package net.ihago.omega.api.socialmedia;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAddFriendsEntryRsp extends AndroidMessage<GetAddFriendsEntryRsp, Builder> {
    public static final ProtoAdapter<GetAddFriendsEntryRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetAddFriendsEntryRsp> CREATOR = null;
    public static final Boolean DEFAULT_ENABLE = null;
    public static final Boolean DEFAULT_EXPOSE = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_LAUNCH_PKG = "";
    public static final String DEFAULT_LAUNCH_URI = "";
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean enable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean expose;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String launch_pkg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String launch_uri;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String text;

    public static final class Builder extends Message.Builder<GetAddFriendsEntryRsp, Builder> {
        public boolean enable;
        public boolean expose;
        public String icon_url;
        public String jump_url;
        public String launch_pkg;
        public String launch_uri;
        public Result result;
        public String text;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAddFriendsEntryRsp build() {
            return new GetAddFriendsEntryRsp(this.result, Boolean.valueOf(this.enable), Boolean.valueOf(this.expose), this.text, this.icon_url, this.jump_url, this.launch_pkg, this.launch_uri, super.buildUnknownFields());
        }

        public Builder enable(Boolean r1) {
            this.enable = r1.booleanValue();
            return this;
        }

        public Builder expose(Boolean r1) {
            this.expose = r1.booleanValue();
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder launch_pkg(String r1) {
            this.launch_pkg = r1;
            return this;
        }

        public Builder launch_uri(String r1) {
            this.launch_uri = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAddFriendsEntryRsp> r0 = ProtoAdapter.newMessageAdapter(GetAddFriendsEntryRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ENABLE = r1;
        DEFAULT_EXPOSE = r1;
    }

    public GetAddFriendsEntryRsp(Result r11, Boolean r12, Boolean r13, String r14, String r15, String r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetAddFriendsEntryRsp(Result r2, Boolean r3, Boolean r4, String r5, String r6, String r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.enable = r3;
        this.expose = r4;
        this.text = r5;
        this.icon_url = r6;
        this.jump_url = r7;
        this.launch_pkg = r8;
        this.launch_uri = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAddFriendsEntryRsp) == true) goto L8;
        return false;
    L8:
        GetAddFriendsEntryRsp r6 = (GetAddFriendsEntryRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.enable, r6.enable) == false) goto L27;
        if (Internal.equals(this.expose, r6.expose) == false) goto L27;
        if (Internal.equals(this.text, r6.text) == false) goto L27;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L27;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L27;
        if (Internal.equals(this.launch_pkg, r6.launch_pkg) == false) goto L27;
        if (Internal.equals(this.launch_uri, r6.launch_uri) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.enable;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.expose;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.text;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.icon_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.jump_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.launch_pkg;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.launch_uri;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L37:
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
        r0.enable = this.enable.booleanValue();
        r0.expose = this.expose.booleanValue();
        r0.text = this.text;
        r0.icon_url = this.icon_url;
        r0.jump_url = this.jump_url;
        r0.launch_pkg = this.launch_pkg;
        r0.launch_uri = this.launch_uri;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
