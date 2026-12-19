package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserUgcTagRes extends AndroidMessage<GetUserUgcTagRes, Builder> {
    public static final ProtoAdapter<GetUserUgcTagRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserUgcTagRes> CREATOR = null;
    public static final Boolean DEFAULT_CREATE_AUTHORITY = null;
    public static final Integer DEFAULT_NEWPOSTCOUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Activity#ADAPTER", tag = 13)
    public final Activity activity_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean create_authority;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagDynamic#ADAPTER", tag = 11)
    public final TagDynamic dynamic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer newPostCount;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", tag = 10)
    public final Tag tag;

    public static final class Builder extends Message.Builder<GetUserUgcTagRes, Builder> {
        public Activity activity_info;
        public boolean create_authority;
        public TagDynamic dynamic;
        public int newPostCount;
        public Result result;
        public Tag tag;

        public Builder() {
        }

        public Builder activity_info(Activity r1) {
            this.activity_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserUgcTagRes build() {
            return new GetUserUgcTagRes(this.result, this.tag, this.dynamic, Integer.valueOf(this.newPostCount), this.activity_info, Boolean.valueOf(this.create_authority), super.buildUnknownFields());
        }

        public Builder create_authority(Boolean r1) {
            this.create_authority = r1.booleanValue();
            return this;
        }

        public Builder dynamic(TagDynamic r1) {
            this.dynamic = r1;
            return this;
        }

        public Builder newPostCount(Integer r1) {
            this.newPostCount = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tag(Tag r1) {
            this.tag = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserUgcTagRes> r0 = ProtoAdapter.newMessageAdapter(GetUserUgcTagRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEWPOSTCOUNT = 0;
        DEFAULT_CREATE_AUTHORITY = Boolean.FALSE;
    }

    public GetUserUgcTagRes(Result r9, Tag r10, TagDynamic r11, Integer r12, Activity r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetUserUgcTagRes(Result r2, Tag r3, TagDynamic r4, Integer r5, Activity r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.tag = r3;
        this.dynamic = r4;
        this.newPostCount = r5;
        this.activity_info = r6;
        this.create_authority = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserUgcTagRes) == true) goto L8;
        return false;
    L8:
        GetUserUgcTagRes r6 = (GetUserUgcTagRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.tag, r6.tag) == false) goto L23;
        if (Internal.equals(this.dynamic, r6.dynamic) == false) goto L23;
        if (Internal.equals(this.newPostCount, r6.newPostCount) == false) goto L23;
        if (Internal.equals(this.activity_info, r6.activity_info) == false) goto L23;
        if (Internal.equals(this.create_authority, r6.create_authority) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Tag r6 = this.tag;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        TagDynamic r9 = this.dynamic;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.newPostCount;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Activity r15 = this.activity_info;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.create_authority;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.tag = this.tag;
        r0.dynamic = this.dynamic;
        r0.newPostCount = this.newPostCount.intValue();
        r0.activity_info = this.activity_info;
        r0.create_authority = this.create_authority.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
