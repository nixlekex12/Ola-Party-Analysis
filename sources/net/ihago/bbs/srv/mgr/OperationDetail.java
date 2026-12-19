package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class OperationDetail extends AndroidMessage<OperationDetail, Builder> {
    public static final ProtoAdapter<OperationDetail> ADAPTER = null;
    public static final Parcelable.Creator<OperationDetail> CREATOR = null;
    public static final String DEFAULT_DISTRIBUTION_STATUS = "";
    public static final Boolean DEFAULT_IS_WHITE_USER = null;
    public static final Long DEFAULT_MARK_TIME = null;
    public static final Integer DEFAULT_SOURCE = null;
    public static final String DEFAULT_TONALITY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String distribution_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> first_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean is_white_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long mark_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> second_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String tonality;

    public static final class Builder extends Message.Builder<OperationDetail, Builder> {
        public String distribution_status;
        public List<String> first_category;
        public boolean is_white_user;
        public long mark_time;
        public List<String> second_category;
        public int source;
        public String tonality;

        public Builder() {
            this.first_category = Internal.newMutableList();
            this.second_category = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OperationDetail build() {
            return new OperationDetail(Integer.valueOf(this.source), Long.valueOf(this.mark_time), this.tonality, this.first_category, this.second_category, this.distribution_status, Boolean.valueOf(this.is_white_user), super.buildUnknownFields());
        }

        public Builder distribution_status(String r1) {
            this.distribution_status = r1;
            return this;
        }

        public Builder first_category(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.first_category = r1;
            return this;
        }

        public Builder is_white_user(Boolean r1) {
            this.is_white_user = r1.booleanValue();
            return this;
        }

        public Builder mark_time(Long r3) {
            this.mark_time = r3.longValue();
            return this;
        }

        public Builder second_category(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.second_category = r1;
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder tonality(String r1) {
            this.tonality = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<OperationDetail> r0 = ProtoAdapter.newMessageAdapter(OperationDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE = 0;
        DEFAULT_MARK_TIME = 0L;
        DEFAULT_IS_WHITE_USER = Boolean.FALSE;
    }

    public OperationDetail(Integer r10, Long r11, String r12, List<String> r13, List<String> r14, String r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public OperationDetail(Integer r2, Long r3, String r4, List<String> r5, List<String> r6, String r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.source = r2;
        this.mark_time = r3;
        this.tonality = r4;
        this.first_category = Internal.immutableCopyOf("first_category", r5);
        this.second_category = Internal.immutableCopyOf("second_category", r6);
        this.distribution_status = r7;
        this.is_white_user = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OperationDetail) == true) goto L8;
        return false;
    L8:
        OperationDetail r6 = (OperationDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.source, r6.source) == false) goto L25;
        if (Internal.equals(this.mark_time, r6.mark_time) == false) goto L25;
        if (Internal.equals(this.tonality, r6.tonality) == false) goto L25;
        if (this.first_category.equals(r6.first_category) == false) goto L25;
        if (this.second_category.equals(r6.second_category) == false) goto L25;
        if (Internal.equals(this.distribution_status, r6.distribution_status) == false) goto L25;
        if (Internal.equals(this.is_white_user, r6.is_white_user) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.mark_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.tonality;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((r8 + r10) * 37) + this.first_category.hashCode()) * 37) + this.second_category.hashCode()) * 37;
        String r12 = this.distribution_status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_white_user;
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
        r0.source = this.source.intValue();
        r0.mark_time = this.mark_time.longValue();
        r0.tonality = this.tonality;
        r0.first_category = Internal.copyOf(this.first_category);
        r0.second_category = Internal.copyOf(this.second_category);
        r0.distribution_status = this.distribution_status;
        r0.is_white_user = this.is_white_user.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
