package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewerInfo extends AndroidMessage<ViewerInfo, Builder> {
    public static final ProtoAdapter<ViewerInfo> ADAPTER = null;
    public static final Parcelable.Creator<ViewerInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_CONTRIBUTION = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer contribution;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ViewerInfo, Builder> {
        public String avatar;
        public int contribution;
        public long uid;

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
        public ViewerInfo build() {
            return new ViewerInfo(Long.valueOf(this.uid), Integer.valueOf(this.contribution), this.avatar, super.buildUnknownFields());
        }

        public Builder contribution(Integer r1) {
            this.contribution = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ViewerInfo> r0 = ProtoAdapter.newMessageAdapter(ViewerInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CONTRIBUTION = 0;
    }

    public ViewerInfo(Long r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ViewerInfo(Long r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.contribution = r3;
        this.avatar = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ViewerInfo) == true) goto L8;
        return false;
    L8:
        ViewerInfo r6 = (ViewerInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.contribution, r6.contribution) == false) goto L17;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L17;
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
        Integer r6 = this.contribution;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.contribution = this.contribution.intValue();
        r0.avatar = this.avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
