package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.MediaFormat;
import com.ycloud.toolbox.log.c;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class MediaExtractorCompositor extends MediaExtractor {
    private ArrayList<RectF> mClipRects;
    private Point mClipSize;
    private String mCurrentKey;
    private String mDirPath;
    private LinkedHashMap<String, MediaExtractor> mExtractors;
    boolean mFirstFrame;
    private MediaExtractorCompositorListener mListener;
    private boolean mNeedRefreshFormat;
    private LinkedHashMap<String, TimeRange> mTimeRanges;
    private int mTotalDuration;
    private int mType;
    private int mVideoChangedType;

    public MediaExtractorCompositor(int r2) {
        super(3);
        this.mCurrentKey = "";
        this.mVideoChangedType = -1;
        this.mFirstFrame = true;
        this.mType = r2;
        this.mExtractors = new LinkedHashMap();
        this.mTimeRanges = new LinkedHashMap();
        this.mApiExtractor = null;
    }

    private int computeTotalDuration() {
        Iterator<Map.Entry<String, MediaExtractor>> r0 = this.mExtractors.entrySet().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = (int) (((long) r1) + getDuration(r0.next().getKey()));
        goto L4
    L6:
        return r1;
    }

    private int getCurrTrackIndex() {
        return getTrackIndex(current());
    }

    private int getTrackIndex(MediaExtractor r5, String r6) {
        if (r5 != null) goto L5;
        return -1;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r5.getTrackCount()) goto L14;
        MediaFormat r2 = r5.getTrackFormat(r1);
        if (r2 == null) goto L13;
        if (r2.getString("mime").startsWith(r6) == false) goto L13;
        return r1;
    L13:
        r1 = r1 + 1;
        goto L7
    L14:
        return -1;
    }

    private void insertConfigInfo(ByteBuffer r4, MediaFormat r5) {
        if (r5 != null) goto L13;
        return;
    L13:
        r4.rewind();     // Catch: Exception -> L12
        if (r5.containsKey("csd-0") == false) goto L9;
        r4.put(r5.getByteBuffer("csd-0"));     // Catch: Exception -> L12
    L9:
        if (r5.containsKey("csd-1") == false) goto L15;
        r4.put(r5.getByteBuffer("csd-1"));     // Catch: Exception -> L12
        return;
    L15:
        return;
    }

    private void seekPreVideos(int r7, int r8) {
        int r0 = 0;
        if (r8 <= r7) goto L11;
        Iterator<Map.Entry<String, MediaExtractor>> r9 = this.mExtractors.entrySet().iterator();
    L6:
        if (r9.hasNext() == false) goto L25;
        Map.Entry<String, MediaExtractor> r1 = r9.next();
        r1.getValue().seekTo(this.mTimeRanges.get(r1.getKey()).mEndDts, 1);
        if (r0 >= r7) goto L26;
        r0 = r0 + 1;
        goto L6
    L26:
        return;
    L25:
        return;
    L11:
        if (r8 >= r7) goto L19;
        Iterator<Map.Entry<String, MediaExtractor>> r10 = this.mExtractors.entrySet().iterator();
        int r2 = 0;
    L14:
        if (r10.hasNext() == false) goto L27;
        Map.Entry<String, MediaExtractor> r3 = r10.next();
        if (r2 < r8) goto L18;
        r3.getValue().seekTo(this.mTimeRanges.get(r3.getKey()).mStartDts, 0);
    L18:
        r2 = r2 + 1;
        goto L14
    L27:
        return;
    }

    private void selectCurrTrack() {
        int r0 = getCurrTrackIndex();
        if (r0 != (-1)) goto L5;
        return;
    L5:
        current().selectTrack(r0);
    }

    public void addCompositorExtractor(String r5, MediaExtractor r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        String r0 = getKeyFromUrl(r5);
        c.j(this, "  MediaExtractorCompositor addCompositorExtractor begin mType " + this.mType + " mCurrentKey " + this.mCurrentKey + " key " + r0 + " url " + r5.toString() + " format " + r6.getTrackFormat(getTrackIndex(r6)));
        monitor-enter(this);
        LinkedHashMap<String, MediaExtractor> r1 = this.mExtractors;     // Catch: Throwable -> L29
        if (r1 != null) goto L9;
    L27:
        monitor-exit(this);     // Catch: Throwable -> L29
        return;
    L9:
        if (r1.containsKey(r0) == true) goto L27;
        this.mExtractors.put(r0, r6);     // Catch: Throwable -> L29
        monitor-exit(this);     // Catch: Throwable -> L29
        TimeRange r2 = new TimeRange();
        getTail(this.mTimeRanges);
        r2.mEndDts = getPhysicDuration(r6);
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L16:
        if (this.mTimeRanges.containsKey(r0) == true) goto L18;
        this.mTimeRanges.put(r0, r2);     // Catch: Throwable -> L24
    L18:
        monitor-exit(this);     // Catch: Throwable -> L24
        MediaExtractorCompositorListener r3 = this.mListener;
        if (r3 == null) goto L22;
        r3.onExtractorAdd(r5, r6, r6.getTrackFormat(getTrackIndex(r6)));
    L22:
        this.mTotalDuration = computeTotalDuration();
        return;
    L29:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public boolean advance() {
        if (checkCurrentExtractor() == true) goto L7;
        return false;
    L7:
        return current().advance();
    }

    protected boolean checkCsdChange(MediaFormat r7, MediaFormat r8, MediaFormat r9, MediaExtractor r10, boolean r11) {
        if (r8 == null) goto L6;
        MediaExtractorCompositorListener r0 = this.mListener;
        if (r0 == null) goto L6;
        r0.onExtractorChanged(r7, r8, r9, r10, r11);
    L6:
        boolean r12 = false;
        this.mVideoChangedType = 0;
        if (r7 == null) goto L18;
        if (r8 == null) goto L18;
        if (r7.containsKey("csd-0") == false) goto L18;
        if (r8.containsKey("csd-0") == false) goto L18;
        if (r7.getByteBuffer("csd-0").equals(r8.getByteBuffer("csd-0")) == true) goto L18;
        r12 = true;
        this.mVideoChangedType = 1;
        if (r8.getString("mime").equals(r7.getString("mime")) == true) goto L18;
        this.mVideoChangedType = 2;
    L18:
        return r12;
    }

    protected boolean checkCsdChange(Integer r8, Integer r9, boolean r10) {
        MediaExtractor r11 = (MediaExtractor) this.mExtractors.values().toArray()[r8.intValue()];
        MediaFormat r2 = r11.getTrackFormat(getTrackIndex(r11));
        MediaFormat r3 = getTrackFormat(getCurrTrackIndex());
        if ((r9.intValue() + 1) >= this.mExtractors.values().size()) goto L5;
        MediaExtractor r12 = (MediaExtractor) this.mExtractors.values().toArray()[r9.intValue() + 1];
        MediaExtractor r5 = r12;
        MediaFormat r4 = r12.getTrackFormat(getTrackIndex(r12));
    L7:
        return checkCsdChange(r2, r3, r4, r5, r10);
    L5:
        r4 = null;
        r5 = null;
        goto L7
    }

    protected boolean checkCurrentExtractor() {
        LinkedHashMap<String, MediaExtractor> r0 = this.mExtractors;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        c.e(this, "  MediaExtractorCompositor checkCurrentExtractor  mType " + this.mType + " mCurrentKey " + this.mCurrentKey + " time 0");
    L10:
        return r1;
    L5:
        if (r0.get(this.mCurrentKey) == null) goto L7;
        r1 = true;
        goto L8
    }

    public boolean contain(String r2) {
        if (this.mExtractors != null) goto L6;
        return false;
    L6:
        String r3 = getKeyFromUrl(r2);
        return this.mExtractors.containsKey(r3);
    }

    protected MediaExtractor current() {
        if (checkCurrentExtractor() == true) goto L7;
        return null;
    L7:
        return this.mExtractors.get(this.mCurrentKey);
    }

    public RectF getClipRect(int r2) {
        ArrayList<RectF> r0 = this.mClipRects;
        if (r0 == null) goto L9;
        if (r2 >= 0) goto L6;
        return null;
    L6:
        if (r2 < r0.size()) goto L8;
        return null;
    L8:
        return this.mClipRects.get(r2);
    L9:
        return null;
    }

    public Point getClipSize() {
        return this.mClipSize;
    }

    public int getCompositorSize() {
        LinkedHashMap<String, MediaExtractor> r0 = this.mExtractors;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.size();
    }

    public int getCompositorType() {
        return this.mType;
    }

    public TimeRange getContinuousTimeRange(String r8) {
        Iterator<Map.Entry<String, TimeRange>> r0 = this.mTimeRanges.entrySet().iterator();
        long r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        Map.Entry<String, TimeRange> r3 = r0.next();
        TimeRange r4 = new TimeRange();
        r4.mStartDts = r3.getValue().mStartDts + r1;
        r4.mEndDts = r3.getValue().mEndDts + r1;
        if (r3.getKey().equals(r8) == true) goto L7;
        r1 = r1 + r3.getValue().mEndDts;
        goto L4
    L7:
        return r4;
    L9:
        return null;
    }

    public RectF getCurrentClipRect() {
        if (this.mClipRects == null) goto L10;
        int r0 = getKeyIndex(this.mCurrentKey);
        if (r0 >= 0) goto L7;
        return null;
    L7:
        if (r0 < this.mClipRects.size()) goto L9;
        return null;
    L9:
        return this.mClipRects.get(r0);
    L10:
        return null;
    }

    public String getCurrentKey() {
        return this.mCurrentKey;
    }

    public long getDuration(String r5) {
        String r6 = getKeyFromUrl(r5);
        monitor-enter(this);
        LinkedHashMap<String, TimeRange> r0 = this.mTimeRanges;     // Catch: Throwable -> L15
        if (r0 != null) goto L8;
        monitor-exit(this);     // Catch: Throwable -> L15
        return 0;
    L8:
        TimeRange r7 = r0.get(r6);     // Catch: Throwable -> L15
        if (r7 != null) goto L12;
        monitor-exit(this);     // Catch: Throwable -> L15
        return 0;
    L12:
        long r1 = r7.mEndDts - r7.mStartDts;     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return r1;
    L15:
        th = move-exception;
        throw th;
    }

    public MediaFormat getFormat(String r3) {
        LinkedHashMap<String, MediaExtractor> r0 = this.mExtractors;
        if (r0 != null) goto L5;
        return null;
    L5:
        MediaExtractor r4 = r0.get(r3);
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.getTrackFormat(getTrackIndex(r4));
    }

    public ArrayList<MediaFormat> getFormats() {
        ArrayList<MediaFormat> r0 = new ArrayList();
        Iterator<MediaExtractor> r1 = this.mExtractors.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        MediaExtractor r2 = r1.next();
        r0.add(r2.getTrackFormat(getTrackIndex(r2)));
        goto L4
    L6:
        return r0;
    }

    public String getKeyFromUrl(String r4) {
        if (this.mDirPath != null) goto L6;
        this.mDirPath = r4.substring(0, r4.lastIndexOf("/"));
    L6:
        return r4.substring(r4.lastIndexOf("/"));
    }

    protected int getKeyIndex(String r5) {
        if (this.mExtractors != null) goto L5;
        return -1;
    L5:
        int r0 = 0;
        monitor-enter(this);
        Iterator<String> r2 = this.mExtractors.keySet().iterator();     // Catch: Throwable -> L17
    L9:
        if (r2.hasNext() == false) goto L15;
        if (r2.next().equals(r5) == true) goto L12;
        r0 = r0 + 1;     // Catch: Throwable -> L17
        goto L9
    L12:
        monitor-exit(this);     // Catch: Throwable -> L17
        return r0;
    L15:
        monitor-exit(this);     // Catch: Throwable -> L17
        return -1;
    L17:
        th = move-exception;
        throw th;
    }

    public String getLastKey() {
        if (checkCurrentExtractor() == true) goto L5;
        return null;
    L5:
        int r0 = getKeyIndex(this.mCurrentKey) - 1;
        if (r0 >= 0) goto L9;
        return null;
    L9:
        return (String) this.mExtractors.keySet().toArray()[r0];
    }

    public String getNextKey() {
        if (checkCurrentExtractor() == true) goto L5;
        return null;
    L5:
        int r0 = getKeyIndex(this.mCurrentKey) + 1;
        if (r0 < this.mExtractors.keySet().size()) goto L9;
        return null;
    L9:
        return (String) this.mExtractors.keySet().toArray()[r0];
    }

    public long getPhysicDuration(MediaExtractor r5) {
        if (r5 != null) goto L5;
        return 0;
    L5:
        int r2 = getTrackIndex(r5);
        if (r2 == (-1)) goto L11;
        MediaFormat r6 = r5.getTrackFormat(r2);
        if (r6.containsKey("durationUs") == true) goto L10;
        return 0;
    L10:
        return r6.getLong("durationUs");
    L11:
        return 0;
    }

    public long getPhysicDuration(String r3) {
        String r4 = getKeyFromUrl(r3);
        LinkedHashMap<String, MediaExtractor> r0 = this.mExtractors;
        if (r0 != null) goto L5;
        return -1;
    L5:
        if (r0.get(r4) != null) goto L8;
        return -1;
    L8:
        return getPhysicDuration(this.mExtractors.get(r4));
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    @TargetApi(18)
    public Map<UUID, byte[]> getPsshInfo() {
        if (checkCurrentExtractor() == true) goto L7;
        return null;
    L7:
        return current().getPsshInfo();
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public int getSampleFlags() {
        if (checkCurrentExtractor() == true) goto L6;
        return -1;
    L6:
        current().getSampleFlags();
        return current().getSampleFlags();
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public long getSampleTime() {
        if (checkCurrentExtractor() == true) goto L6;
        return -1;
    L6:
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L8:
        if (this.mExtractors.size() != 1) goto L12;
        long r0 = current().getSampleTime();     // Catch: Throwable -> L23
        monitor-exit(this);     // Catch: Throwable -> L23
        return r0;
    L12:
        Iterator<Map.Entry<String, MediaExtractor>> r1 = this.mExtractors.entrySet().iterator();     // Catch: Throwable -> L23
        long r3 = 0;
    L14:
        if (r1.hasNext() == false) goto L21;
        Map.Entry<String, MediaExtractor> r5 = r1.next();     // Catch: Throwable -> L23
        if (this.mCurrentKey.equals(r5.getKey()) == true) goto L17;
        r3 = r3 + this.mTimeRanges.get(r5.getKey()).mEndDts;     // Catch: Throwable -> L23
        goto L14
    L17:
        long r4 = r3 + r5.getValue().getSampleTime();     // Catch: Throwable -> L23
        monitor-exit(this);     // Catch: Throwable -> L23
        return r4;
    L21:
        monitor-exit(this);     // Catch: Throwable -> L23
        return 0;
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public int getSampleTrackIndex() {
        if (checkCurrentExtractor() == true) goto L7;
        return -1;
    L7:
        return current().getSampleTrackIndex();
    }

    public <K, V> Map.Entry<K, V> getTail(LinkedHashMap<K, V> r3) {
        Iterator<Map.Entry<K, V>> r4 = r3.entrySet().iterator();
        Map.Entry<K, V> r0 = null;
    L4:
        if (r4.hasNext() == false) goto L6;
        r0 = r4.next();
        goto L4
    L6:
        return r0;
    }

    public TimeRange getTimeRange(String r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.mTimeRanges == null) goto L6;
        String r3 = getKeyFromUrl(r2);     // Catch: Throwable -> L11
        TimeRange r4 = this.mTimeRanges.get(r3);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r4;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return null;
    }

    public final LinkedHashMap<String, TimeRange> getTimeRanges() {
        return this.mTimeRanges;
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public int getTrackCount() {
        if (checkCurrentExtractor() == true) goto L7;
        return -1;
    L7:
        return current().getTrackCount();
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public MediaFormat getTrackFormat(int r4) {
        if (checkCurrentExtractor() == true) goto L5;
        return null;
    L5:
        if (r4 == (-1)) goto L23;
        MediaFormat r5 = current().getTrackFormat(r4);
        if (this.mTotalDuration != 0) goto L16;
        monitor-enter(this);
        this.mTotalDuration = computeTotalDuration();     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L16:
        if (r5 == null) goto L18;
        r5.setLong("durationUs", this.mTotalDuration);
    L18:
        return r5;
    L23:
        return null;
    }

    public int getTrackIndex(MediaExtractor r2) {
        if (this.mType != 0) goto L5;
        String r0 = "video/";
    L7:
        return getTrackIndex(r2, r0);
    L5:
        r0 = "audio/";
        goto L7
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    @TargetApi(16)
    public int getTrackIndex(String r2) {
        if (checkCurrentExtractor() == true) goto L7;
        return -1;
    L7:
        return current().getTrackIndex(r2);
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public int getType() {
        if (checkCurrentExtractor() == true) goto L7;
        return -1;
    L7:
        return current().getType();
    }

    public void makeCurrent(String r2) {
        String r3 = getKeyFromUrl(r2);
        LinkedHashMap<String, MediaExtractor> r0 = this.mExtractors;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.containsKey(r3) == false) goto L10;
        this.mCurrentKey = r3;
        return;
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public int readSampleData(ByteBuffer r19, int r20) {
        if (checkCurrentExtractor() == true) goto L6;
        return -1;
    L6:
        if (this.mExtractors.size() == 1) goto L8;
        TimeRange r11 = this.mTimeRanges.get(this.mCurrentKey);
        if (r11 != null) goto L15;
        return -1;
    L15:
        long r1 = current().getSampleTime();
        MediaFormat r3 = getTrackFormat(getCurrTrackIndex());
        if (this.mNeedRefreshFormat == false) goto L20;
        insertConfigInfo(r19, r3);
        this.mNeedRefreshFormat = false;
        return r19.position();
    L20:
        if (r1 <= r11.mEndDts) goto L22;
    L24:
        int r0 = -1;
    L25:
        int r2 = getKeyIndex(this.mCurrentKey);
        if (r2 != (-1)) goto L28;
        return -1;
    L28:
        long r14 = current().getSampleTime();
        this.mVideoChangedType = -1;
        if (r0 < 0) goto L35;
        if (r14 == (-1)) goto L35;
        if (r14 > r11.mEndDts) goto L35;
    L49:
        if (this.mFirstFrame == false) goto L51;
        this.mVideoChangedType = 0;
        this.mFirstFrame = false;
    L58:
        return r0;
    L51:
        if (r0 == (-1)) goto L57;
        if (r0 != 0) goto L56;
        if (r14 == (-1)) goto L57;
    L56:
        if (r14 < this.mTotalDuration) goto L58;
    L57:
        this.mFirstFrame = true;
    L35:
        if (r2 >= (this.mExtractors.size() - 1)) goto L49;
        int r4 = r2 + 1;
        this.mCurrentKey = (String) this.mExtractors.keySet().toArray()[r4];
        selectCurrTrack();
        MediaFormat r5 = getTrackFormat(getCurrTrackIndex());
        int r6 = r4 + 1;
        if (r6 >= this.mExtractors.values().size()) goto L39;
        MediaExtractor r7 = (MediaExtractor) this.mExtractors.values().toArray()[r6];
        MediaExtractor r16 = r7;
        MediaFormat r8 = r7.getTrackFormat(getTrackIndex(r7));
    L40:
        this.mVideoChangedType = 0;
        boolean r9 = checkCsdChange(r3, r5, r8, r16, false);
        int r10 = this.mVideoChangedType;
        if (r10 != 1) goto L44;
        insertConfigInfo(r19, r5);
        int r12 = r19.position();
    L47:
        c.j(this, "MediaExtractorCompositor readSampleData next mType " + this.mType + " mCurrentKey " + this.mCurrentKey + " sampleTime " + getSampleTime() + " mEndDts " + r11.mEndDts + " formatChanged " + r9 + " mVideoChangedType " + this.mVideoChangedType);
        r0 = r12;
        goto L49
    L44:
        if (r10 != 2) goto L46;
        r12 = -1;
        goto L47
    L46:
        r12 = current().readSampleData(r19, r19.position());
        goto L47
    L39:
        r8 = null;
        r16 = null;
        goto L40
    L22:
        if (r1 == (-1)) goto L24;
        r0 = current().readSampleData(r19, r20);
        goto L25
    L8:
        if (this.mFirstFrame == false) goto L11;
        this.mVideoChangedType = 0;
        this.mFirstFrame = false;
    L11:
        return current().readSampleData(r19, r20);
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public void release() {
        if (checkCurrentExtractor() == true) goto L5;
        return;
    L5:
        monitor-enter(this);
        Iterator<MediaExtractor> r0 = this.mExtractors.values().iterator();     // Catch: Throwable -> L19
    L8:
        if (r0.hasNext() == false) goto L10;
        r0.next().release();     // Catch: Throwable -> L19
        goto L8
    L10:
        this.mExtractors.clear();     // Catch: Throwable -> L19
        this.mExtractors = null;     // Catch: Throwable -> L19
        LinkedHashMap<String, TimeRange> r1 = this.mTimeRanges;     // Catch: Throwable -> L19
        if (r1 == null) goto L13;
        r1.clear();     // Catch: Throwable -> L19
        this.mTimeRanges = null;     // Catch: Throwable -> L19
    L13:
        ArrayList<RectF> r2 = this.mClipRects;     // Catch: Throwable -> L19
        if (r2 == null) goto L16;
        r2.clear();     // Catch: Throwable -> L19
        this.mClipRects = null;     // Catch: Throwable -> L19
    L16:
        monitor-exit(this);     // Catch: Throwable -> L19
        this.mListener = null;
        this.mDirPath = null;
        return;
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    protected void renewExtractor(int r6) {
        if (checkCurrentExtractor() == true) goto L5;
        return;
    L5:
        Iterator<Map.Entry<String, MediaExtractor>> r0 = this.mExtractors.entrySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L13;
        Map.Entry<String, MediaExtractor> r1 = r0.next();
        String r2 = r1.getKey();
        r1.getValue().renewExtractor(r6);
        r1.getValue().setDataSource(this.mDirPath + r2);     // Catch: IOException -> L11
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    protected long resetCurrentKeyByPTS(long r12) {
        if (this.mExtractors != null) goto L5;
        return -1;
    L5:
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L7:
        if (this.mExtractors.size() != 1) goto L11;
        this.mCurrentKey = (String) this.mExtractors.keySet().toArray()[0];     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return 0;
    L11:
        Iterator<Map.Entry<String, MediaExtractor>> r0 = this.mExtractors.entrySet().iterator();     // Catch: Throwable -> L26
        long r6 = 0;
    L13:
        if (r0.hasNext() == false) goto L24;
        Map.Entry<String, MediaExtractor> r3 = r0.next();     // Catch: Throwable -> L26
        if (this.mTimeRanges.get(r3.getKey()) == null) goto L16;
        long r8 = this.mTimeRanges.get(r3.getKey()).mEndDts + r6;     // Catch: Throwable -> L26
        if (r8 > r12) goto L20;
        r6 = r8;
        goto L13
    L20:
        this.mCurrentKey = r3.getKey();     // Catch: Throwable -> L26
        selectCurrTrack();     // Catch: Throwable -> L26
        long r13 = r12 - r6;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return r13;
    L16:
        monitor-exit(this);     // Catch: Throwable -> L26
        return 0;
    L24:
        monitor-exit(this);     // Catch: Throwable -> L26
        return -1;
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public void seekTo(long r6, int r8) {
        this.mVideoChangedType = -1;
        if (checkCurrentExtractor() == true) goto L6;
        return;
    L6:
        if (this.mExtractors.size() != 1) goto L9;
        current().seekTo(r6, r8);
        return;
    L9:
        int r0 = getKeyIndex(this.mCurrentKey);
        long r7 = resetCurrentKeyByPTS(r6);
        if (r7 != (-1)) goto L13;
        return;
    L13:
        if (checkCurrentExtractor() == true) goto L15;
        return;
    L15:
        int r2 = getKeyIndex(this.mCurrentKey);
        seekPreVideos(r0, r2);
        current().seekTo(r7, r8);
        if (r0 == r2) goto L19;
        this.mVideoChangedType = 0;
        this.mNeedRefreshFormat = checkCsdChange(Integer.valueOf(r0), Integer.valueOf(r2), true);
        return;
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public void selectTrack(int r2) {
        if (checkCurrentExtractor() == true) goto L5;
        return;
    L5:
        current().selectTrack(r2);
    }

    public void setListener(MediaExtractorCompositorListener r1) {
        this.mListener = r1;
    }

    public boolean setTimeRange(String r6, TimeRange r7) {
        String r8 = getKeyFromUrl(r6);
        monitor-enter(this);
        LinkedHashMap<String, TimeRange> r0 = this.mTimeRanges;     // Catch: Throwable -> L20
        if (r0 == null) goto L18;
        if (r0.containsKey(r8) == false) goto L18;
        LinkedHashMap<String, MediaExtractor> r1 = this.mExtractors;     // Catch: Throwable -> L20
        if (r1 == null) goto L18;
        long r2 = getPhysicDuration(r1.get(r8));     // Catch: Throwable -> L20
        if (r7.mEndDts <= r2) goto L14;
        r7.mEndDts = r2;     // Catch: Throwable -> L20
    L14:
        this.mTimeRanges.put(r8, r7);     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return true;
    L18:
        monitor-exit(this);     // Catch: Throwable -> L20
        return false;
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public void setUseType(int r2) {
        if (checkCurrentExtractor() == true) goto L5;
        return;
    L5:
        current().setUseType(r2);
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public void unselectTrack(int r2) {
        if (checkCurrentExtractor() == true) goto L5;
        return;
    L5:
        current().unselectTrack(r2);
    }

    public void updateClipRects(ArrayList<RectF> r7) {
        if (r7 != null) goto L5;
        this.mClipRects = null;
        return;
    L5:
        this.mClipRects = new ArrayList();
        Iterator<RectF> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        RectF r0 = r8.next();
        this.mClipRects.add(new RectF(Math.round(r0.left * 1000.0f) / 1000.0f, Math.round(r0.top * 1000.0f) / 1000.0f, Math.round(r0.right * 1000.0f) / 1000.0f, Math.round(r0.bottom * 1000.0f) / 1000.0f));
        goto L7
    L9:
        this.mVideoChangedType = 0;
    }

    public void updateClipSize(Point r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.mClipSize = new Point(r3.x, r3.y);
    }

    @Override // com.ycloud.svplayer.MediaExtractor
    public int videoChangedType() {
        LinkedHashMap<String, MediaExtractor> r0 = this.mExtractors;
        if (r0 != null) goto L5;
    L9:
        return -1;
    L5:
        if (r0.size() < 1) goto L9;
        int r1 = this.mVideoChangedType;
        this.mVideoChangedType = -1;
        return r1;
    }
}
