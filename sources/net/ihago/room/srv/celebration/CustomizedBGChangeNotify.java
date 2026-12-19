package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CustomizedBGChangeNotify extends AndroidMessage<CustomizedBGChangeNotify, Builder> {
    public static final ProtoAdapter<CustomizedBGChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<CustomizedBGChangeNotify> CREATOR = null;
    public static final Integer DEFAULT_AUDIT_STATUS = null;
    public static final Integer DEFAULT_CHANGE_REASON = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer audit_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer change_reason;

    @WireField(adapter = "net.ihago.room.srv.celebration.CustomizedBackgroundInfo#ADAPTER", tag = 12)
    public final CustomizedBackgroundInfo customized_upload_bg_list;

    public static final class Builder extends Message.Builder<CustomizedBGChangeNotify, Builder> {
        public int audit_status;
        public int change_reason;
        public CustomizedBackgroundInfo customized_upload_bg_list;

        public Builder() {
        }

        public Builder audit_status(Integer r1) {
            this.audit_status = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CustomizedBGChangeNotify build() {
            return new CustomizedBGChangeNotify(Integer.valueOf(this.change_reason), Integer.valueOf(this.audit_status), this.customized_upload_bg_list, super.buildUnknownFields());
        }

        public Builder change_reason(Integer r1) {
            this.change_reason = r1.intValue();
            return this;
        }

        public Builder customized_upload_bg_list(CustomizedBackgroundInfo r1) {
            this.customized_upload_bg_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CustomizedBGChangeNotify> r0 = ProtoAdapter.newMessageAdapter(CustomizedBGChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHANGE_REASON = 0;
        DEFAULT_AUDIT_STATUS = 0;
    }

    public CustomizedBGChangeNotify(Integer r2, Integer r3, CustomizedBackgroundInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CustomizedBGChangeNotify(Integer r2, Integer r3, CustomizedBackgroundInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.change_reason = r2;
        this.audit_status = r3;
        this.customized_upload_bg_list = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CustomizedBGChangeNotify) == true) goto L8;
        return false;
    L8:
        CustomizedBGChangeNotify r6 = (CustomizedBGChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.change_reason, r6.change_reason) == false) goto L17;
        if (Internal.equals(this.audit_status, r6.audit_status) == false) goto L17;
        if (Internal.equals(this.customized_upload_bg_list, r6.customized_upload_bg_list) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.change_reason;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.audit_status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CustomizedBackgroundInfo r9 = this.customized_upload_bg_list;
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
        r0.change_reason = this.change_reason.intValue();
        r0.audit_status = this.audit_status.intValue();
        r0.customized_upload_bg_list = this.customized_upload_bg_list;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
