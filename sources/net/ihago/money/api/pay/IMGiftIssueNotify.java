package net.ihago.money.api.pay;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class IMGiftIssueNotify extends AndroidMessage<IMGiftIssueNotify, Builder> {
    public static final ProtoAdapter<IMGiftIssueNotify> ADAPTER = null;
    public static final Parcelable.Creator<IMGiftIssueNotify> CREATOR = null;
    public static final String DEFAULT_ICONURL = "";
    public static final Integer DEFAULT_ISSUE_NUM = null;
    public static final Long DEFAULT_PROP_ID = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String iconURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer issue_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long prop_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<IMGiftIssueNotify, Builder> {
        public String iconURL;
        public int issue_num;
        public long prop_id;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IMGiftIssueNotify build() {
            return new IMGiftIssueNotify(Long.valueOf(this.uid), Long.valueOf(this.prop_id), Integer.valueOf(this.issue_num), this.iconURL, super.buildUnknownFields());
        }

        public Builder iconURL(String r1) {
            this.iconURL = r1;
            return this;
        }

        public Builder issue_num(Integer r1) {
            this.issue_num = r1.intValue();
            return this;
        }

        public Builder prop_id(Long r3) {
            this.prop_id = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IMGiftIssueNotify> r0 = ProtoAdapter.newMessageAdapter(IMGiftIssueNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_PROP_ID = 0L;
        DEFAULT_ISSUE_NUM = 0;
    }

    public IMGiftIssueNotify(Long r7, Long r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public IMGiftIssueNotify(Long r2, Long r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.prop_id = r3;
        this.issue_num = r4;
        this.iconURL = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IMGiftIssueNotify) == true) goto L8;
        return false;
    L8:
        IMGiftIssueNotify r6 = (IMGiftIssueNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L19;
        if (Internal.equals(this.issue_num, r6.issue_num) == false) goto L19;
        if (Internal.equals(this.iconURL, r6.iconURL) == false) goto L19;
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
        Long r6 = this.prop_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.issue_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.iconURL;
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
        r0.prop_id = this.prop_id.longValue();
        r0.issue_num = this.issue_num.intValue();
        r0.iconURL = this.iconURL;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
