package net.ihago.room.api.relationchainrrec;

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
public final class GetSuperiorGroupsRes extends AndroidMessage<GetSuperiorGroupsRes, Builder> {
    public static final ProtoAdapter<GetSuperiorGroupsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSuperiorGroupsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.relationchainrrec.GroupInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<GroupInfo> groups;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> slideshow_avatar;

    public static final class Builder extends Message.Builder<GetSuperiorGroupsRes, Builder> {
        public List<GroupInfo> groups;
        public Result result;
        public List<String> slideshow_avatar;

        public Builder() {
            this.groups = Internal.newMutableList();
            this.slideshow_avatar = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSuperiorGroupsRes build() {
            return new GetSuperiorGroupsRes(this.result, this.groups, this.slideshow_avatar, super.buildUnknownFields());
        }

        public Builder groups(List<GroupInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.groups = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder slideshow_avatar(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.slideshow_avatar = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSuperiorGroupsRes> r0 = ProtoAdapter.newMessageAdapter(GetSuperiorGroupsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSuperiorGroupsRes(Result r2, List<GroupInfo> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetSuperiorGroupsRes(Result r2, List<GroupInfo> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.groups = Internal.immutableCopyOf("groups", r3);
        this.slideshow_avatar = Internal.immutableCopyOf("slideshow_avatar", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSuperiorGroupsRes) == true) goto L8;
        return false;
    L8:
        GetSuperiorGroupsRes r6 = (GetSuperiorGroupsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.groups.equals(r6.groups) == false) goto L17;
        if (this.slideshow_avatar.equals(r6.slideshow_avatar) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.groups.hashCode()) * 37) + this.slideshow_avatar.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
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
        r0.groups = Internal.copyOf(this.groups);
        r0.slideshow_avatar = Internal.copyOf(this.slideshow_avatar);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
