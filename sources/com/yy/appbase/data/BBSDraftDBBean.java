package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class BBSDraftDBBean implements b {
    String atIndexList;
    String atNickList;
    int atType;
    String atUidList;
    String audioPath;
    String content;
    String coverUrl;

    @Id
    long id;

    @Index
    long index;
    String mtvSongId;
    String photoPathList;
    String songName;
    String tagContent;
    String tagID;
    String title;
    int type;
    int videoDuration;
    long videoFrom;
    String videoPath;

    public BBSDraftDBBean() {
        this.videoFrom = -1;
    }

    public void A(String r1) {
        this.photoPathList = r1;
    }

    public void B(String r1) {
        this.songName = r1;
    }

    public void C(String r1) {
        this.tagContent = r1;
    }

    public void D(String r1) {
        this.tagID = r1;
    }

    public void E(int r1) {
        this.type = r1;
    }

    public void F(int r1) {
        this.videoDuration = r1;
    }

    public void G(long r1) {
        this.videoFrom = r1;
    }

    public void H(String r1) {
        this.videoPath = r1;
    }

    public String a(List<String> r2) {
        return new com.google.gson.e().u(r2);
    }

    public List<String> b() {
        ArrayList r0 = new ArrayList();
        JSONArray r1 = new JSONArray(this.photoPathList);     // Catch: Exception -> L8
        int r2 = 0;
    L5:
        if (r2 >= r1.length()) goto L10;
        r0.add(r1.getString(r2));     // Catch: Exception -> L8
        r2 = r2 + 1;
    L10:
        return r0;
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public String c() {
        return this.atIndexList;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public String d() {
        return this.atNickList;
    }

    public int e() {
        return this.atType;
    }

    public String f() {
        return this.atUidList;
    }

    public String g() {
        return this.audioPath;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(this.index);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public String h() {
        return this.content;
    }

    public String i() {
        return this.coverUrl;
    }

    public String j() {
        return this.mtvSongId;
    }

    public String k() {
        return this.songName;
    }

    public String l() {
        return this.tagContent;
    }

    public String m() {
        return this.tagID;
    }

    public String n() {
        return this.title;
    }

    public int o() {
        return this.videoDuration;
    }

    public long p() {
        return this.videoFrom;
    }

    public String q() {
        return this.videoPath;
    }

    public void r(String r1) {
        this.atIndexList = r1;
    }

    public void s(String r1) {
        this.atNickList = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void t(int r1) {
        this.atType = r1;
    }

    public void u(String r1) {
        this.atUidList = r1;
    }

    public void v(String r1) {
        this.audioPath = r1;
    }

    public void w(String r1) {
        this.content = r1;
    }

    public void x(String r1) {
        this.coverUrl = r1;
    }

    public void y(long r1) {
        this.index = r1;
    }

    public void z(String r1) {
        this.mtvSongId = r1;
    }
}
