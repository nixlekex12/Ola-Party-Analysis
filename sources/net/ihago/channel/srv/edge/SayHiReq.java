package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SayHiReq extends AndroidMessage<SayHiReq, Builder> {
    public static final ProtoAdapter<SayHiReq> ADAPTER = null;
    public static final Parcelable.Creator<SayHiReq> CREATOR = null;
    public static final String DEFAULT_SAYHI_CONTENT = "";
    public static final Integer DEFAULT_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> dates;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 14)
    public final List<Integer> operations;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String sayhi_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 13)
    public final List<Integer> sexes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer tab_type;

    public static final class Builder extends Message.Builder<SayHiReq, Builder> {
        public List<String> dates;
        public List<Integer> operations;
        public String sayhi_content;
        public List<Integer> sexes;
        public int tab_type;

        public Builder() {
            this.dates = Internal.newMutableList();
            this.sexes = Internal.newMutableList();
            this.operations = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SayHiReq build() {
            return new SayHiReq(Integer.valueOf(this.tab_type), this.dates, this.sexes, this.operations, this.sayhi_content, super.buildUnknownFields());
        }

        public Builder dates(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.dates = r1;
            return this;
        }

        public Builder operations(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.operations = r1;
            return this;
        }

        public Builder sayhi_content(String r1) {
            this.sayhi_content = r1;
            return this;
        }

        public Builder sexes(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.sexes = r1;
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SayHiReq> r0 = ProtoAdapter.newMessageAdapter(SayHiReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_TYPE = 0;
    }

    public SayHiReq(Integer r8, List<String> r9, List<Integer> r10, List<Integer> r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SayHiReq(Integer r2, List<String> r3, List<Integer> r4, List<Integer> r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.tab_type = r2;
        this.dates = Internal.immutableCopyOf("dates", r3);
        this.sexes = Internal.immutableCopyOf("sexes", r4);
        this.operations = Internal.immutableCopyOf("operations", r5);
        this.sayhi_content = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SayHiReq) == true) goto L8;
        return false;
    L8:
        SayHiReq r6 = (SayHiReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L21;
        if (this.dates.equals(r6.dates) == false) goto L21;
        if (this.sexes.equals(r6.sexes) == false) goto L21;
        if (this.operations.equals(r6.operations) == false) goto L21;
        if (Internal.equals(this.sayhi_content, r6.sayhi_content) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tab_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((((r1 + r4) * 37) + this.dates.hashCode()) * 37) + this.sexes.hashCode()) * 37) + this.operations.hashCode()) * 37;
        String r6 = this.sayhi_content;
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
        r0.tab_type = this.tab_type.intValue();
        r0.dates = Internal.copyOf(this.dates);
        r0.sexes = Internal.copyOf(this.sexes);
        r0.operations = Internal.copyOf(this.operations);
        r0.sayhi_content = this.sayhi_content;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
