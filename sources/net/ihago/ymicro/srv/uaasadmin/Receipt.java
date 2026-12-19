package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Receipt extends AndroidMessage<Receipt, Builder> {
    public static final ProtoAdapter<Receipt> ADAPTER = null;
    public static final Parcelable.Creator<Receipt> CREATOR = null;
    public static final String DEFAULT_PIC_ID = "";
    public static final String DEFAULT_PLATFORM_TYPE = "";
    public static final String DEFAULT_RECEIPT_FILE_NAME = "";
    public static final String DEFAULT_RECEIPT_NO = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pic_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> pic_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String platform_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String receipt_file_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String receipt_no;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public final List<String> receipt_urls;

    public static final class Builder extends Message.Builder<Receipt, Builder> {
        public String pic_id;
        public List<String> pic_ids;
        public String platform_type;
        public String receipt_file_name;
        public String receipt_no;
        public List<String> receipt_urls;

        public Builder() {
            this.pic_ids = Internal.newMutableList();
            this.receipt_urls = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Receipt build() {
            return new Receipt(this.pic_id, this.receipt_file_name, this.platform_type, this.receipt_no, this.pic_ids, this.receipt_urls, super.buildUnknownFields());
        }

        public Builder pic_id(String r1) {
            this.pic_id = r1;
            return this;
        }

        public Builder pic_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.pic_ids = r1;
            return this;
        }

        public Builder platform_type(String r1) {
            this.platform_type = r1;
            return this;
        }

        public Builder receipt_file_name(String r1) {
            this.receipt_file_name = r1;
            return this;
        }

        public Builder receipt_no(String r1) {
            this.receipt_no = r1;
            return this;
        }

        public Builder receipt_urls(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.receipt_urls = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Receipt> r0 = ProtoAdapter.newMessageAdapter(Receipt.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Receipt(String r9, String r10, String r11, String r12, List<String> r13, List<String> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Receipt(String r2, String r3, String r4, String r5, List<String> r6, List<String> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.pic_id = r2;
        this.receipt_file_name = r3;
        this.platform_type = r4;
        this.receipt_no = r5;
        this.pic_ids = Internal.immutableCopyOf("pic_ids", r6);
        this.receipt_urls = Internal.immutableCopyOf("receipt_urls", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Receipt) == true) goto L8;
        return false;
    L8:
        Receipt r6 = (Receipt) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.pic_id, r6.pic_id) == false) goto L23;
        if (Internal.equals(this.receipt_file_name, r6.receipt_file_name) == false) goto L23;
        if (Internal.equals(this.platform_type, r6.platform_type) == false) goto L23;
        if (Internal.equals(this.receipt_no, r6.receipt_no) == false) goto L23;
        if (this.pic_ids.equals(r6.pic_ids) == false) goto L23;
        if (this.receipt_urls.equals(r6.receipt_urls) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pic_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.receipt_file_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.platform_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.receipt_no;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((((r11 + r3) * 37) + this.pic_ids.hashCode()) * 37) + this.receipt_urls.hashCode();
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
        r0.pic_id = this.pic_id;
        r0.receipt_file_name = this.receipt_file_name;
        r0.platform_type = this.platform_type;
        r0.receipt_no = this.receipt_no;
        r0.pic_ids = Internal.copyOf(this.pic_ids);
        r0.receipt_urls = Internal.copyOf(this.receipt_urls);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
