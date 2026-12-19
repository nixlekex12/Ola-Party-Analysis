package net.ihago.ymicro.api.hmtagmgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpdateMTTagsReq extends AndroidMessage<UpdateMTTagsReq, Builder> {
    public static final ProtoAdapter<UpdateMTTagsReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateMTTagsReq> CREATOR = null;
    public static final String DEFAULT_BOOK_NAME = "";
    public static final Long DEFAULT_CHARM_VALUES = null;
    public static final Integer DEFAULT_MSG_NUM = null;
    public static final String DEFAULT_OPEN_ID = "";
    public static final Integer DEFAULT_TAG_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String book_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long charm_values;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer msg_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String open_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer tag_type;

    @WireField(adapter = "net.ihago.ymicro.api.hmtagmgr.TagMultiLangInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<TagMultiLangInfo> tags;

    public static final class Builder extends Message.Builder<UpdateMTTagsReq, Builder> {
        public String book_name;
        public long charm_values;
        public int msg_num;
        public String open_id;
        public int tag_type;
        public List<TagMultiLangInfo> tags;

        public Builder() {
            this.tags = Internal.newMutableList();
        }

        public Builder book_name(String r1) {
            this.book_name = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateMTTagsReq build() {
            return new UpdateMTTagsReq(this.open_id, Long.valueOf(this.charm_values), Integer.valueOf(this.tag_type), this.book_name, Integer.valueOf(this.msg_num), this.tags, super.buildUnknownFields());
        }

        public Builder charm_values(Long r3) {
            this.charm_values = r3.longValue();
            return this;
        }

        public Builder msg_num(Integer r1) {
            this.msg_num = r1.intValue();
            return this;
        }

        public Builder open_id(String r1) {
            this.open_id = r1;
            return this;
        }

        public Builder tag_type(Integer r1) {
            this.tag_type = r1.intValue();
            return this;
        }

        public Builder tags(List<TagMultiLangInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateMTTagsReq> r0 = ProtoAdapter.newMessageAdapter(UpdateMTTagsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHARM_VALUES = 0L;
        DEFAULT_TAG_TYPE = 0;
        DEFAULT_MSG_NUM = 0;
    }

    public UpdateMTTagsReq(String r9, Long r10, Integer r11, String r12, Integer r13, List<TagMultiLangInfo> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public UpdateMTTagsReq(String r2, Long r3, Integer r4, String r5, Integer r6, List<TagMultiLangInfo> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.open_id = r2;
        this.charm_values = r3;
        this.tag_type = r4;
        this.book_name = r5;
        this.msg_num = r6;
        this.tags = Internal.immutableCopyOf("tags", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateMTTagsReq) == true) goto L8;
        return false;
    L8:
        UpdateMTTagsReq r6 = (UpdateMTTagsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.open_id, r6.open_id) == false) goto L23;
        if (Internal.equals(this.charm_values, r6.charm_values) == false) goto L23;
        if (Internal.equals(this.tag_type, r6.tag_type) == false) goto L23;
        if (Internal.equals(this.book_name, r6.book_name) == false) goto L23;
        if (Internal.equals(this.msg_num, r6.msg_num) == false) goto L23;
        if (this.tags.equals(r6.tags) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.open_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.charm_values;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.tag_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.book_name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.msg_num;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.tags.hashCode();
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
        r0.open_id = this.open_id;
        r0.charm_values = this.charm_values.longValue();
        r0.tag_type = this.tag_type.intValue();
        r0.book_name = this.book_name;
        r0.msg_num = this.msg_num.intValue();
        r0.tags = Internal.copyOf(this.tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
