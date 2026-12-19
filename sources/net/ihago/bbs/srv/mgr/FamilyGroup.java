package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FamilyGroup extends AndroidMessage<FamilyGroup, Builder> {
    public static final ProtoAdapter<FamilyGroup> ADAPTER = null;
    public static final Parcelable.Creator<FamilyGroup> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_MEMBERS = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String text;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<FamilyGroup, Builder> {
        public String avatar;
        public long members;
        public String name;
        public String text;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyGroup build() {
            return new FamilyGroup(this.avatar, this.name, this.text, this.users, Long.valueOf(this.members), super.buildUnknownFields());
        }

        public Builder members(Long r3) {
            this.members = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyGroup> r0 = ProtoAdapter.newMessageAdapter(FamilyGroup.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MEMBERS = 0L;
    }

    public FamilyGroup(String r8, String r9, String r10, List<UserInfo> r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public FamilyGroup(String r2, String r3, String r4, List<UserInfo> r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.avatar = r2;
        this.name = r3;
        this.text = r4;
        this.users = Internal.immutableCopyOf("users", r5);
        this.members = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyGroup) == true) goto L8;
        return false;
    L8:
        FamilyGroup r6 = (FamilyGroup) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L21;
        if (Internal.equals(this.name, r6.name) == false) goto L21;
        if (Internal.equals(this.text, r6.text) == false) goto L21;
        if (this.users.equals(r6.users) == false) goto L21;
        if (Internal.equals(this.members, r6.members) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.avatar;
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
        String r9 = this.text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.users.hashCode()) * 37;
        Long r12 = this.members;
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
        r0.avatar = this.avatar;
        r0.name = this.name;
        r0.text = this.text;
        r0.users = Internal.copyOf(this.users);
        r0.members = this.members.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
