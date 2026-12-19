package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetActivityPersonalPageRes extends AndroidMessage<GetActivityPersonalPageRes, Builder> {
    public static final ProtoAdapter<GetActivityPersonalPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetActivityPersonalPageRes> CREATOR = null;
    public static final String DEFAULT_IMG_URL = "";
    public static final Integer DEFAULT_INTERACT_INDEX = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_POST_COUNT = null;
    public static final Integer DEFAULT_RANK = null;
    public static final String DEFAULT_TIPS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String img_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final Map<String, Integer> interact_detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer interact_index;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.AcitivityMsg#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<AcitivityMsg> msgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer post_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer rank;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String tips;

    public static final class Builder extends Message.Builder<GetActivityPersonalPageRes, Builder> {
        public String img_url;
        public Map<String, Integer> interact_detail;
        public int interact_index;
        public List<AcitivityMsg> msgs;
        public String name;
        public int post_count;
        public int rank;
        public Result result;
        public String tips;

        public Builder() {
            this.interact_detail = Internal.newMutableMap();
            this.msgs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetActivityPersonalPageRes build() {
            return new GetActivityPersonalPageRes(this.result, this.name, this.img_url, Integer.valueOf(this.post_count), Integer.valueOf(this.interact_index), Integer.valueOf(this.rank), this.tips, this.interact_detail, this.msgs, super.buildUnknownFields());
        }

        public Builder img_url(String r1) {
            this.img_url = r1;
            return this;
        }

        public Builder interact_detail(Map<String, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.interact_detail = r1;
            return this;
        }

        public Builder interact_index(Integer r1) {
            this.interact_index = r1.intValue();
            return this;
        }

        public Builder msgs(List<AcitivityMsg> r1) {
            Internal.checkElementsNotNull(r1);
            this.msgs = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder post_count(Integer r1) {
            this.post_count = r1.intValue();
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tips(String r1) {
            this.tips = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetActivityPersonalPageRes> r0 = ProtoAdapter.newMessageAdapter(GetActivityPersonalPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POST_COUNT = 0;
        DEFAULT_INTERACT_INDEX = 0;
        DEFAULT_RANK = 0;
    }

    public GetActivityPersonalPageRes(Result r12, String r13, String r14, Integer r15, Integer r16, Integer r17, String r18, Map<String, Integer> r19, List<AcitivityMsg> r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetActivityPersonalPageRes(Result r2, String r3, String r4, Integer r5, Integer r6, Integer r7, String r8, Map<String, Integer> r9, List<AcitivityMsg> r10, ByteString r11) {
        super(ADAPTER, r11);
        this.result = r2;
        this.name = r3;
        this.img_url = r4;
        this.post_count = r5;
        this.interact_index = r6;
        this.rank = r7;
        this.tips = r8;
        this.interact_detail = Internal.immutableCopyOf("interact_detail", r9);
        this.msgs = Internal.immutableCopyOf("msgs", r10);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetActivityPersonalPageRes) == true) goto L8;
        return false;
    L8:
        GetActivityPersonalPageRes r6 = (GetActivityPersonalPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (Internal.equals(this.name, r6.name) == false) goto L29;
        if (Internal.equals(this.img_url, r6.img_url) == false) goto L29;
        if (Internal.equals(this.post_count, r6.post_count) == false) goto L29;
        if (Internal.equals(this.interact_index, r6.interact_index) == false) goto L29;
        if (Internal.equals(this.rank, r6.rank) == false) goto L29;
        if (Internal.equals(this.tips, r6.tips) == false) goto L29;
        if (this.interact_detail.equals(r6.interact_detail) == false) goto L29;
        if (this.msgs.equals(r6.msgs) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.img_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.post_count;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.interact_index;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.rank;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.tips;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = ((((r20 + r3) * 37) + this.interact_detail.hashCode()) * 37) + this.msgs.hashCode();
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.name = this.name;
        r0.img_url = this.img_url;
        r0.post_count = this.post_count.intValue();
        r0.interact_index = this.interact_index.intValue();
        r0.rank = this.rank.intValue();
        r0.tips = this.tips;
        r0.interact_detail = Internal.copyOf(this.interact_detail);
        r0.msgs = Internal.copyOf(this.msgs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
