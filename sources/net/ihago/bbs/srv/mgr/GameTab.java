package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.game.UserData;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GameTab extends AndroidMessage<GameTab, Builder> {
    public static final ProtoAdapter<GameTab> ADAPTER = null;
    public static final Parcelable.Creator<GameTab> CREATOR = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Tag> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    @WireField(adapter = "net.ihago.bbs.srv.game.UserData#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UserData> users;

    public static final class Builder extends Message.Builder<GameTab, Builder> {
        public List<Tag> tags;
        public String title;
        public List<UserData> users;

        public Builder() {
            this.tags = Internal.newMutableList();
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameTab build() {
            return new GameTab(this.title, this.tags, this.users, super.buildUnknownFields());
        }

        public Builder tags(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder users(List<UserData> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameTab> r0 = ProtoAdapter.newMessageAdapter(GameTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameTab(String r2, List<Tag> r3, List<UserData> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GameTab(String r2, List<Tag> r3, List<UserData> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.title = r2;
        this.tags = Internal.immutableCopyOf("tags", r3);
        this.users = Internal.immutableCopyOf("users", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameTab) == true) goto L8;
        return false;
    L8:
        GameTab r6 = (GameTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.title, r6.title) == false) goto L17;
        if (this.tags.equals(r6.tags) == false) goto L17;
        if (this.users.equals(r6.users) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.tags.hashCode()) * 37) + this.users.hashCode();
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
        r0.title = this.title;
        r0.tags = Internal.copyOf(this.tags);
        r0.users = Internal.copyOf(this.users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
