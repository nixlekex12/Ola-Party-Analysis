package net.ihago.chatroom.srv.gameplugin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "net.ihago.chatroom.srv.gameplugin.NotifyGameFinish#ADAPTER", tag = 12)
    public final NotifyGameFinish game_finish;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.chatroom.srv.gameplugin.NotifyStartGame#ADAPTER", tag = 11)
    public final NotifyStartGame start_game;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        public String cid;
        public NotifyGameFinish game_finish;
        public Header header;
        public NotifyStartGame start_game;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this.header, this.uris, this.cid, this.start_game, this.game_finish, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder game_finish(NotifyGameFinish r1) {
            this.game_finish = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder start_game(NotifyStartGame r1) {
            this.start_game = r1;
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Notify(Header r8, List<Integer> r9, String r10, NotifyStartGame r11, NotifyGameFinish r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public Notify(Header r2, List<Integer> r3, String r4, NotifyStartGame r5, NotifyGameFinish r6, ByteString r7) {
        super(ADAPTER, r7);
        this.header = r2;
        this.uris = Internal.immutableCopyOf("uris", r3);
        this.cid = r4;
        this.start_game = r5;
        this.game_finish = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (this.uris.equals(r6.uris) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.start_game, r6.start_game) == false) goto L21;
        if (Internal.equals(this.game_finish, r6.game_finish) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uris.hashCode()) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        NotifyStartGame r9 = this.start_game;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        NotifyGameFinish r12 = this.game_finish;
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
        r0.header = this.header;
        r0.uris = Internal.copyOf(this.uris);
        r0.cid = this.cid;
        r0.start_game = this.start_game;
        r0.game_finish = this.game_finish;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
