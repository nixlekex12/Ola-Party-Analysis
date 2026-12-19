package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ShareInfo extends AndroidMessage<ShareInfo, Builder> {
    public static final ProtoAdapter<ShareInfo> ADAPTER = null;
    public static final Parcelable.Creator<ShareInfo> CREATOR = null;
    public static final String DEFAULT_IM_PIC_URL = "";
    public static final String DEFAULT_SHARE_PIC_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String im_pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String share_pic_url;

    public static final class Builder extends Message.Builder<ShareInfo, Builder> {
        public String im_pic_url;
        public String share_pic_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ShareInfo build() {
            return new ShareInfo(this.share_pic_url, this.im_pic_url, super.buildUnknownFields());
        }

        public Builder im_pic_url(String r1) {
            this.im_pic_url = r1;
            return this;
        }

        public Builder share_pic_url(String r1) {
            this.share_pic_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ShareInfo> r0 = ProtoAdapter.newMessageAdapter(ShareInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ShareInfo(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ShareInfo(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.share_pic_url = r2;
        this.im_pic_url = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShareInfo) == true) goto L8;
        return false;
    L8:
        ShareInfo r6 = (ShareInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.share_pic_url, r6.share_pic_url) == false) goto L15;
        if (Internal.equals(this.im_pic_url, r6.im_pic_url) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.share_pic_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.im_pic_url;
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
        r0.share_pic_url = this.share_pic_url;
        r0.im_pic_url = this.im_pic_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
