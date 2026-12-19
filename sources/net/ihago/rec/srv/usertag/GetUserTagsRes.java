package net.ihago.rec.srv.usertag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserTagsRes extends AndroidMessage<GetUserTagsRes, Builder> {
    public static final ProtoAdapter<GetUserTagsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserTagsRes> CREATOR = null;
    public static final Boolean DEFAULT_ISENTRANCESHOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean isEntranceShow;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.rec.srv.usertag.UserTagItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserTagItem> user_tag_items;

    public static final class Builder extends Message.Builder<GetUserTagsRes, Builder> {
        public boolean isEntranceShow;
        public Result result;
        public List<UserTagItem> user_tag_items;

        public Builder() {
            this.user_tag_items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserTagsRes build() {
            return new GetUserTagsRes(this.result, this.user_tag_items, Boolean.valueOf(this.isEntranceShow), super.buildUnknownFields());
        }

        public Builder isEntranceShow(Boolean r1) {
            this.isEntranceShow = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user_tag_items(List<UserTagItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_tag_items = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserTagsRes> r0 = ProtoAdapter.newMessageAdapter(GetUserTagsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ISENTRANCESHOW = Boolean.FALSE;
    }

    public GetUserTagsRes(Result r2, List<UserTagItem> r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetUserTagsRes(Result r2, List<UserTagItem> r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.user_tag_items = Internal.immutableCopyOf("user_tag_items", r3);
        this.isEntranceShow = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserTagsRes) == true) goto L8;
        return false;
    L8:
        GetUserTagsRes r6 = (GetUserTagsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.user_tag_items.equals(r6.user_tag_items) == false) goto L17;
        if (Internal.equals(this.isEntranceShow, r6.isEntranceShow) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.user_tag_items.hashCode()) * 37;
        Boolean r6 = this.isEntranceShow;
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
        r0.result = this.result;
        r0.user_tag_items = Internal.copyOf(this.user_tag_items);
        r0.isEntranceShow = this.isEntranceShow.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
