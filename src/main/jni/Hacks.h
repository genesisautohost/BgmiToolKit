#ifndef REPUBLIC_CHEAT_IMPORTANT_HACKS_H
#define REPUBLIC_CHEAT_IMPORTANT_HACKS_H

#include "socket.h"
#include "ColorRandom.h"
#include "backend/Login.h"
//#include "KittyMemory/MemoryPatch.h"

Request request;
Response response;


float x,y;
char extra[30];
int botCount, playerCount;
int setLineThicknes,setBoxThicknes, setSkelThicknes, setposline, boxstyle,stylehealth,countStyle,stylealert;
int clrLineA,clrLineR,clrLineG,clrLineB;
int clrBoxA,clrBoxR,clrBoxG,clrBoxB;
int clrSkelA,clrSkelR,clrSkelG,clrSkelB;
int clrHeadA,clrHeadR,clrHeadG,clrHeadB;

Color clrHealth,clrLine,clrSkeleton,clrHead,clrAlert,clrbox,clrfilledbox,headclr,skeclr,bxclr,bxfillclr,clrPov,clrPv,clrln,clrID;

Options options{1,-1,3,false,1,false,200,200,0,false,660};
Memory memory{false,false,false};

//TODO : VISIBILITY CHECK
bool colorPosCenter(float sWidth, float smMx, float sHeight, float posT, float eWidth, float emMx, float eHeight, float posB) {
    if (sWidth >= smMx && sHeight >= posT && eWidth <= emMx && eHeight <= posB) {
        return true;
    }
    return false;
} //END FUNCTION 1

//TODO : FPS DATA
uint64_t GetTickCount() {
    using namespace std::chrono;
    return duration_cast<milliseconds>(steady_clock::now().time_since_epoch()).count();
}

class Interval {
private:
    int initial_;

public:
    inline Interval() : initial_(GetTickCount()) {}

    virtual ~Interval() {}

    inline unsigned int value() const {
        return GetTickCount() - initial_;
    }
};

class FPS {
protected:
    int32_t m_fps;
    int32_t m_fpscount;
    Interval m_fpsinterval;

public:
    FPS() : m_fps(0), m_fpscount(0) {}

    void Update() {
        m_fpscount++;
        if (m_fpsinterval.value() > 1000) {
            m_fps = m_fpscount;
            m_fpscount = 0;
            m_fpsinterval = Interval();
        }
    }

    int32_t get() const {
        return m_fps;
    }
};

FPS m_fps;


void DrawESP(ESP esp, int screenWidth, int screenHeight) {
    m_fps.Update();
    char *tsr = OBFUSCATE("Frame Rate");
    std::string Str = std::string(tsr);
    Str += std::to_string((int) m_fps.get());
    esp.DrawText(Color(12, 235, 23), "VIP INJECTOR 2.9", Vec2(screenWidth / 7, screenHeight / 1.10f), 30);
    esp.DrawText(Color(255,0,0),  "", Vec2(screenWidth / 6.4, screenHeight / 1.1), 37);
    esp.DrawText(Color(255, 0, 0), "RULES PLAY SAFE", Vec2(screenWidth / 7, screenHeight / 1.15f), 30);
   esp.DrawText(Color(255,0,0),  "", Vec2(screenWidth / 6.4, screenHeight / 1.1), 37);
    esp.DrawTextBold(Color(255, 0, 0), "", Vec2(screenWidth / 2, screenHeight / 18.55f), 50);
    esp.DrawTextBold(Color(255,255,0), Str.c_str(), Vec2(210, 80), 26);
    esp.DrawTextMode(Color(255, 255, 0), "",Vec2(screenWidth / 5 , screenHeight / 1.05),screenHeight / 45);

     if (true)
                {
                    if (countStyle == 1)
                    {
                
         

                sprintf(extra, "%d", botCount);
                esp.DrawText(Color(255, 255, 255), "BOT",
                             Vec2(screenWidth / 2 - 60, 80), 25);

                esp.DrawText(Color(255, 255, 255), extra,
                             Vec2(screenWidth / 2 - 60, 130), 29);

                sprintf(extra, "%d", playerCount);
                esp.DrawText(Color(232, 0, 12), "PLAYER",
                             Vec2(screenWidth / 2 + 60, 80), 25);

                esp.DrawText(Color(232, 0, 12), extra,
                             Vec2(screenWidth / 2 + 60, 130), 29);

                esp.DrawText(Color(255, 255, 255), "﹀",
                             Vec2(screenWidth / 2, 165), 39);
                esp.DrawText(Color(255, 255, 255), "____    ____",
                             Vec2(screenWidth / 2, 140), 39);
            

                    }
                    else if (countStyle == 2)
                    {
                        char linearkontol[50];
                        if (response.InLobby)
                        {
                            sprintf(linearkontol, "Lobby");
                        }
                        else
                        {
                            sprintf(extra, "Enemies : %d ", playerCount);
        esp.DrawText(Color(255, 51, 51), extra,
                     Vec2(screenWidth / 2 - screenHeight / 6, screenHeight / 10.8),
                     screenHeight / 27);
        sprintf(extra, "Bot : %d", botCount);
        esp.DrawText(Color(255, 255, 255), extra,
                     Vec2(screenWidth / 2 + screenHeight / 7.5, screenHeight / 10.8),
                     screenHeight / 27);
        esp.DrawLine(Color(0, 0, 0), 3, Vec2(screenWidth / 2, screenHeight / 18),
                     Vec2(screenWidth / 2, screenHeight / 10.5));
                        }
                        
                    }
                    else if (countStyle == 3)
                    {
                        if (botCount + playerCount > 0)
                        {
                            esp.DrawEnemyCount(Color(255, 165, 0),
                                               Vec2(screenWidth / 2 - screenHeight / 10,
                                                    screenHeight / 16),
                                               Vec2(screenWidth / 2 + screenHeight / 10,
                                                    screenHeight / 10.5));
                            sprintf(extra, "%d", playerCount + botCount);
                            esp.DrawText(Color(0, 0, 0), extra,
                                         Vec2(screenWidth / 2, screenHeight / 11.3),
                                         screenHeight / 35);
                        }
                        else
                        {
                            esp.DrawEnemyCount(Color(24, 154, 30),
                                               Vec2(screenWidth / 2 - screenHeight / 10,
                                                    screenHeight / 16),
                                               Vec2(screenWidth / 2 + screenHeight / 10,
                                                    screenHeight / 10.5));
                            esp.DrawText(Color(0, 0, 0), extra,
                                         Vec2(screenWidth / 2, screenHeight / 11.3),
                                         screenHeight / 35);
                            if (response.InLobby)
                            {
                                sprintf(extra, "LOBBY");
                            }
                            else
                            {
                                sprintf(extra, "CLEAR");
                            }
                        }
                    }
                    else if (countStyle == 4)
                    {
                        if (botCount + playerCount > 0)
                        {
                            sprintf(extra, "%d", botCount + playerCount);
                        }
                        else if (response.InLobby)
                        {
                            sprintf(extra, "LOBBY");
                        }
                        else
                        {
                            sprintf(extra, "CLEAR");
                        }


                        if (botCount + playerCount > 0)
                        {
                            esp.DrawFilledRect(Color(255, 0, 0, 40),
                                               Vec2(screenWidth / 2 - screenHeight / 12,
                                                    screenHeight / 19),
                                               Vec2(screenWidth / 2 + screenHeight / 12,
                                                    screenHeight / 10));
                            esp.DrawRect(Color(255, 0, 0, 255), 3,
                                         Vec2(screenWidth / 2 - screenHeight / 12,
                                              screenHeight / 19),
                                         Vec2(screenWidth / 2 + screenHeight / 12,
                                              screenHeight / 10));
                            esp.DrawText(Color(255, 255, 255), extra,
                                         Vec2(screenWidth / 2,
                                              screenHeight / 11.5), screenHeight / 32);

                        }
                        else
                        {
                            esp.DrawFilledRect(Color(0, 255, 0, 50),    // green
                                               Vec2(screenWidth / 2 - screenHeight / 12,
                                                    screenHeight / 19),
                                               Vec2(screenWidth / 2 + screenHeight / 12,
                                                    screenHeight / 10));
                            esp.DrawRect(Color(0, 255, 0, 255), 3,
                                         Vec2(screenWidth / 2 - screenHeight / 12,
                                              screenHeight / 19),
                                         Vec2(screenWidth / 2 + screenHeight / 12,
                                              screenHeight / 10));


                            esp.DrawText(Color(255, 255, 255), extra,
                                         Vec2(screenWidth / 2,
                                              screenHeight / 11.5), screenHeight / 32);


                        }
                    }
                }
             	if (!g_Token.empty() && !g_Auth.empty() && g_Token == g_Auth) {
                botCount = 0;
                playerCount = 0;
                request.ScreenHeight = screenHeight;
                request.ScreenWidth = screenWidth;
                request.Mode = InitMode;
                request.options = options; //for aimbot
                request.memory = memory;
                send((void *) &request, sizeof(request));
                receive((void *) &response);
                if (response.Success) {
                    float textsize = screenHeight / 50;
                    for (int i = 0; i < response.PlayerCount; i++) {
                        x = response.Players[i].HeadLocation.x;
                        y = response.Players[i].HeadLocation.y;
                        if (response.Players[i].isBot) {
                            botCount++;
                            clrLine = Color(255, 255, 255, 255);
                            clrSkeleton = Color(255, 255, 255, 255);
                            clrHead = Color(255, 255, 255, 180);
                            clrAlert = Color(255, 255, 255, 80);
                            clrbox = Color(255, 255, 255, 255);
                            clrfilledbox = Color(255, 255, 255, 35);
                        } else {
                            playerCount++;
                            clrLine = Color(clrLineR, clrLineG, clrLineB, clrLineA);
                            clrSkeleton = Color(clrSkelR, clrSkelG, clrSkelB, clrSkelA);
                            clrHead = Color(clrHeadR, clrHeadG, clrHeadB, clrHeadA);
                            clrAlert = Color(38, 105, 255);
                            clrbox = Color(clrBoxR, clrBoxG, clrBoxB, clrBoxA);
                            clrfilledbox = Color(clrBoxR, clrBoxG, clrBoxB, 40);
                        }


                        float magic_number = (response.Players[i].Distance * response.fov);
                        float namewidht = (screenWidth / 6) / magic_number;
                        float pp4 =  (screenWidth / 2) / magic_number;
                        float pp2 = namewidht / 2;
                        
                        
                        
                        
                        
                        
                        
                        
                        
                        float mx = (screenWidth / 4) / magic_number;
                        float my = (screenWidth / 1.38) / magic_number;
                        float top = y - my + (screenWidth / 1.7) / magic_number;
                        float bottom = response.Players[i].Bone.lAn.y + my -
                                       (screenWidth / 1.7) / magic_number;
                        Vec2 screen(screenWidth, screenHeight);
                        Color _colorByDistance = colorByDistance((int)response.Players[i].Distance, 255);
                        Color _ColorTeamById = TeamById((int)response.Players[i].TeamID, 150);
                        Color _ColorTeamById2 = TeamById((int)response.Players[i].TeamID, 255);
                        Color clrID = _clrID((int)response.Players[i].TeamID, 150);
                        Color clrID2 = _clrID2((int)response.Players[i].TeamID, 255);
                        float mScale = screenHeight / (float) 1080;
                        float textsize = screenHeight / 50;

                        //TODO : VISCHECK 2
                        bool playerInCenter = colorPosCenter(screenWidth / 2, x - mx,
                                                             screenHeight / 2, top, screenWidth / 2,
                                                             x + mx, screenHeight / 2, bottom);

                        //NEW FUNCTION
                        if (isVisibility) {
                            headclr = playerInCenter ? Color::Green() : clrHead;
                            skeclr = playerInCenter ? Color::Green() : clrSkeleton;
                            bxclr = playerInCenter ? Color::Green() : clrbox;
                            bxfillclr = playerInCenter ? Color::Green2() : clrfilledbox;
                            clrln = playerInCenter ? Color::Green() : clrLine;
                        } else {
                            headclr = clrHead;
                            skeclr = clrSkeleton;
                            bxclr = clrbox;
                            bxfillclr = clrfilledbox;
                            clrln = clrLine;
                        } //END


                        //Start Skeleton
                        if (response.Players[i].HeadLocation.z != 1) {
                            // On Screen
                            if (x > -50 && x < screenWidth + 50) {

                                if (isSkeletonBones && response.Players[i].Bone.isBone) {  //Skelton
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.neck.x,
                                                         response.Players[i].Bone.neck.y),
                                                    Vec2(response.Players[i].Bone.cheast.x,
                                                         response.Players[i].Bone.cheast.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.cheast.x,
                                                         response.Players[i].Bone.cheast.y),
                                                    Vec2(response.Players[i].Bone.pelvis.x,
                                                         response.Players[i].Bone.pelvis.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.neck.x,
                                                         response.Players[i].Bone.neck.y),
                                                    Vec2(response.Players[i].Bone.lSh.x,
                                                         response.Players[i].Bone.lSh.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.neck.x,
                                                         response.Players[i].Bone.neck.y),
                                                    Vec2(response.Players[i].Bone.rSh.x,
                                                         response.Players[i].Bone.rSh.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.lSh.x,
                                                         response.Players[i].Bone.lSh.y),
                                                    Vec2(response.Players[i].Bone.lElb.x,
                                                         response.Players[i].Bone.lElb.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.rSh.x,
                                                         response.Players[i].Bone.rSh.y),
                                                    Vec2(response.Players[i].Bone.rElb.x,
                                                         response.Players[i].Bone.rElb.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.lElb.x,
                                                         response.Players[i].Bone.lElb.y),
                                                    Vec2(response.Players[i].Bone.lWr.x,
                                                         response.Players[i].Bone.lWr.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.rElb.x,
                                                         response.Players[i].Bone.rElb.y),
                                                    Vec2(response.Players[i].Bone.rWr.x,
                                                         response.Players[i].Bone.rWr.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.pelvis.x,
                                                         response.Players[i].Bone.pelvis.y),
                                                    Vec2(response.Players[i].Bone.lTh.x,
                                                         response.Players[i].Bone.lTh.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.pelvis.x,
                                                         response.Players[i].Bone.pelvis.y),
                                                    Vec2(response.Players[i].Bone.rTh.x,
                                                         response.Players[i].Bone.rTh.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.lTh.x,
                                                         response.Players[i].Bone.lTh.y),
                                                    Vec2(response.Players[i].Bone.lKn.x,
                                                         response.Players[i].Bone.lKn.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.rTh.x,
                                                         response.Players[i].Bone.rTh.y),
                                                    Vec2(response.Players[i].Bone.rKn.x,
                                                         response.Players[i].Bone.rKn.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.lKn.x,
                                                         response.Players[i].Bone.lKn.y),
                                                    Vec2(response.Players[i].Bone.lAn.x,
                                                         response.Players[i].Bone.lAn.y));
                                    esp.DrawSkelton(skeclr, setSkelThicknes,
                                                    Vec2(response.Players[i].Bone.rKn.x,
                                                         response.Players[i].Bone.rKn.y),
                                                    Vec2(response.Players[i].Bone.rAn.x,
                                                         response.Players[i].Bone.rAn.y));
                                }
                               
                                // Player Box
                                if (isPlayerBox) {
                                    if (boxstyle == 1){        
                                        esp.DrawRect1(bxclr,setBoxThicknes ,
                                                  Vec2(x - namewidht, top),
                                                  Vec2(x + namewidht, bottom));                        
                                    } else if (boxstyle == 2) {
                                        esp.DrawRect1(bxclr,setBoxThicknes,
                                                  Vec2(x - namewidht, top),
                                                  Vec2(x + namewidht, bottom));
                                        esp.DrawFilledRect(bxclr, 
                                                  Vec2(x - namewidht, top),
                                                  Vec2(x + namewidht, bottom));
                                    } else if (boxstyle == 3) {
                                          //top 
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x + pp2, top),
                                              Vec2(x + namewidht, top));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x - pp2, top),
                                              Vec2(x - namewidht, top));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x + namewidht, top),
                                              Vec2(x + namewidht, top + pp2));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x - namewidht, top),
                                              Vec2(x - namewidht, top + pp2));
                                         //bottom
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x + pp2, bottom),
                                              Vec2(x + namewidht, bottom));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x - pp2, bottom),
                                              Vec2(x - namewidht, bottom));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x - namewidht, bottom),
                                              Vec2(x - namewidht, bottom - pp2));
                                         esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x + namewidht, bottom),
                                              Vec2(x + namewidht, bottom - pp2));    
                                    } else if (boxstyle == 4 )  {
                                          //top 
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x + pp2, top),
                                              Vec2(x + namewidht, top));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x - pp2, top),
                                              Vec2(x - namewidht, top));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x + namewidht, top),
                                              Vec2(x + namewidht, top + pp2));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x - namewidht, top),
                                              Vec2(x - namewidht, top + pp2));
                                         //bottom
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x + pp2, bottom),
                                              Vec2(x + namewidht, bottom));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x - pp2, bottom),
                                              Vec2(x - namewidht, bottom));
                                        esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x - namewidht, bottom),
                                              Vec2(x - namewidht, bottom - pp2));
                                         esp.DrawLinePlayer(bxclr, setBoxThicknes,
                                               Vec2(x + namewidht, bottom),
                                              Vec2(x + namewidht, bottom - pp2));
                                              esp.DrawFilledRect(bxfillclr, 
                                                  Vec2(x - namewidht, top),
                                                  Vec2(x + namewidht, bottom));
                                          
                                    }
                                    
                                }
    //Player Health
                    if (isPlayerHealth) {
                        float healthLength = screenWidth / 24;
                        if (healthLength < mx)
                            healthLength = mx;
                        if (response.Players[i].Health < 25)
                            clrHealth = Color(255, 0, 0,185);
                        else if (response.Players[i].Health < 50)
                            clrHealth = Color(255, 204, 0,185);
                        else if (response.Players[i].Health < 75)
                            clrHealth = Color(255, 255, 0, 185);
                        else
                            clrHealth = Color(58, 157, 95, 225);
                        if (response.Players[i].Health == 0)
                            esp.DrawText(Color(255, 0, 0), "Knock",
                                         Vec2(x, top - screenHeight / 200), textsize),
                                    screenHeight / 27;
                        else {
                            esp.DrawFilledRect(clrHealth,
                                               Vec2(x - healthLength, top - screenHeight / 30),
                                               Vec2(x - healthLength +
                                                    (2 * healthLength) *
                                                    response.Players[i].Health /
                                                    100, top - screenHeight / 225));
                            esp.DrawRect(Color(0, 0, 0), screenHeight / 640,
                                         Vec2(x - healthLength, top - screenHeight / 30),
                                         Vec2(x + healthLength, top - screenHeight / 255));
                        }
                    }

                    //Player Head
                    if (isPlayerHead){
                        esp.DrawFilledCircle(clrHead,Vec2(response.Players[i].HeadLocation.x,response.Players[i].HeadLocation.y),screenHeight /12 /magic_number);
                    }

                    //Player Names
                    if (isPlayerName && response.Players[i].isBot) {
                        sprintf(extra, "Bot");
                        esp.DrawText(Color(255, 255, 255), extra,
                                     Vec2(x, top - 12),
                                      textsize);
                    } else if (isPlayerName) {
                        esp.DrawName(Color().White(),
                                     response.Players[i].PlayerNameByte,
                                     response.Players[i].TeamID,
                                     Vec2(response.Players[i].HeadLocation.x,
                                          top - 12),
                                     textsize);
                    
                    }

                    if (isPlayerDist) {
                        sprintf(extra, "%0.0f M", response.Players[i].Distance);
                        esp.DrawText(Color(247, 175, 63,255), extra,
                                     Vec2(x, bottom + screenHeight / 45),
                                     textsize);
                    }
                    // weapon text only
                    if (isPlayerWeaponText && response.Players[i].Weapon.isWeapon) {
                        /*esp.DrawWeapon(Color(247, 175, 63), response.Players[i].Weapon.id,
                                       response.Players[i].Weapon.ammo,response.Players[i].Weapon.ammo2,
                                       Vec2(x, top - 65), 20.0f);*/
                        esp.DrawWeapon(Color(247, 175, 63,255), response.Players[i].Weapon.id,  response.Players[i].Weapon.ammo,response.Players[i].Weapon.ammo2,
                                       Vec2(x - 45, top - 45), textsize);
                    }

                    // weapon  icon
                    if (isPlayerWeapon && response.Players[i].Weapon.isWeapon) {
                        esp.DrawWeaponIcon(response.Players[i].Weapon.id,
                                           Vec2(x - screenWidth / 42,
                                                top - screenHeight / 15));
                    }
                }
            }
              if (stylealert == 1) {
                  if (response.Players[i].HeadLocation.z == 1.0f) {
                if(!isPlayer360Alert)
                    continue;
                if (y > screenHeight - screenHeight / 12)
                    y = screenHeight - screenHeight / 12;
                else if (y < screenHeight / 12)
                    y = screenHeight / 12;
                if (x < screenWidth / 2) {
                  //  esp.DrawFilledCircle(Color(255, 0, 0, 80), Vec2(screenWidth, y),screenHeight / 18);
                    esp.DrawRect(Color(255,255,255),2,Vec2(screenWidth - 100, y -40),Vec2(screenWidth ,y + 20));
                    esp.DrawFilledRect(Color(255, 0, 0, 80),Vec2(screenWidth - 100, y - 40),Vec2(screenWidth ,y + 20));
                    sprintf(extra, "%0.0f m", response.Players[i].Distance);
                    esp.DrawText(Color(255, 255, 255, 255), extra,
                                 Vec2(screenWidth - screenWidth / 80, y), textsize);

                } else {
                   // esp.DrawFilledCircle(Color(255, 0, 0, 80), Vec2(0, y),screenHeight / 18);
                    esp.DrawRect(Color(255,255,255),2,Vec2(0 , y - 40),Vec2(0 + 100,y + 20));
                    esp.DrawFilledRect(Color(0, 255, 0, 80),Vec2(0, y - 40),Vec2(0 + 100,y + 20));
                    sprintf(extra, "%0.0f m", response.Players[i].Distance);
                    esp.DrawText(Color(255, 255, 255, 255), extra,
                                 Vec2(screenWidth / 80, y), textsize);
                }
            }
            else if (x < -screenWidth / 10 || x > screenWidth + screenWidth / 10) {
                if(!isPlayer360Alert)
                    continue;
                if (y > screenHeight - screenHeight / 12)
                    y = screenHeight - screenHeight / 12;
                else if (y < screenHeight / 12)
                    y = screenHeight / 12;
                if (x > screenWidth / 2) {
                   // esp.DrawFilledCircle(Color(255, 0, 0, 80), Vec2(screenWidth, y),screenHeight / 18);
                    esp.DrawRect(Color(255,255,255),2,Vec2(screenWidth - 100, y - 40),Vec2(screenWidth ,y + 20));
                    esp.DrawFilledRect(Color(255, 0, 0, 180),Vec2(screenWidth - 100, y - 40),Vec2(screenWidth ,y + 20));
                    sprintf(extra, "%0.0f m", response.Players[i].Distance);
                    esp.DrawText(Color(255, 255, 255, 255), extra,
                                 Vec2(screenWidth - screenWidth / 80, y), textsize);
                } else {
                   // esp.DrawFilledCircle(Color(255, 0, 0, 80), Vec2(0, y),screenHeight / 18);
                    esp.DrawRect(Color(255,255,255),2,Vec2(0, y - 40),Vec2(0 + 100 ,y + 20));
                    esp.DrawFilledRect(Color(0, 255, 0, 180),Vec2(0, y - 40),Vec2(0 + 100 ,y + 20));
                    sprintf(extra, "%0.0f m", response.Players[i].Distance);
                    esp.DrawText(Color(255, 255, 255, 255), extra,
                                 Vec2(screenWidth / 80, y), textsize);
                }
            } else if (isPlayerLine) {
                            if (setposline == 1) {
                                esp.DrawLinePlayer(clrln, setLineThicknes,
                                               Vec2(screenWidth / 2, screenHeight / 8),
                                              Vec2(x, top - screenHeight / 32));   
                            } else if (setposline == 2) {
                                esp.DrawLinePlayer(clrln, setLineThicknes,
                                               Vec2(screenWidth / 2, screenHeight / 2),
                                              // Vec2(x, bottom));
                                              Vec2(x, top - screenHeight / top));
                            } else if (setposline == 3) {
                                esp.DrawLinePlayer(clrln, setLineThicknes,
                                               Vec2(screenWidth / 2, screenHeight / 1),
                                               Vec2(x, bottom));
                                              
                            }
                            
                        } 
              } else if (stylealert == 2) {
              if (response.Players[i].HeadLocation.z == 1.0f) {
                        if(!isPlayer360Alert)
                            continue;
                        if (y > screenHeight - screenHeight / 12)
                            y = screenHeight - screenHeight / 12;
                        else if (y < screenHeight / 12)
                            y = screenHeight / 12;
                        if (x < screenWidth / 2) {
                            esp.DrawFilledCircle(Color(255, 0, 0, 80), Vec2(screenWidth, y),
                                                 screenHeight / 14);
                            sprintf(extra, "%0.0f m", response.Players[i].Distance);

                            esp.DrawText(Color(255, 255, 255, 200), extra,
                                         Vec2(screenWidth - screenWidth / 80, y), textsize);

                        } else {
                            esp.DrawFilledCircle(Color(255, 0, 0, 80), Vec2(0, y),
                                                 screenHeight / 14);
                            sprintf(extra, "%0.0f m", response.Players[i].Distance);
                            esp.DrawText(Color(255, 255, 255, 200), extra,
                                         Vec2(screenWidth / 80, y), textsize);
                        }
                    }
                    else if (x < -screenWidth / 10 || x > screenWidth + screenWidth / 10) {
                        if(!isPlayer360Alert)
                            continue;
                        if (y > screenHeight - screenHeight / 12)
                            y = screenHeight - screenHeight / 12;
                        else if (y < screenHeight / 12)
                            y = screenHeight / 12;
                        if (x > screenWidth / 2) {
                            esp.DrawFilledCircle(Color(255, 0, 0, 80), Vec2(screenWidth, y),screenHeight / 14);
                            sprintf(extra, "%0.0f m", response.Players[i].Distance);
                            esp.DrawText(Color(255, 255, 255, 200), extra,
                                         Vec2(screenWidth - screenWidth / 80, y), textsize);
                        } else {
                            esp.DrawFilledCircle(Color(255, 0, 0, 80), Vec2(0, y),screenHeight / 14);
                            sprintf(extra, "%0.0f m", response.Players[i].Distance);
                            esp.DrawText(Color(255, 255, 255, 200), extra,
                                         Vec2(screenWidth / 80, y), textsize);
                        }
                    } else if (isPlayerLine) {
                            if (setposline == 1) {
                                esp.DrawLinePlayer(clrln, setLineThicknes,
                                               Vec2(screenWidth / 2, screenHeight / 8),
                                              Vec2(x, top - screenHeight / 32));   
                            } else if (setposline == 2) {
                                esp.DrawLinePlayer(clrln, setLineThicknes,
                                               Vec2(screenWidth / 2, screenHeight / 2),
                                              // Vec2(x, bottom));
                                              Vec2(x, top - screenHeight / top));
                            } else if (setposline == 3) {
                                esp.DrawLinePlayer(clrln, setLineThicknes,
                                               Vec2(screenWidth / 2, screenHeight / 1),
                                               Vec2(x, bottom));
                                              
                            }
                            
                        } 
              }
                        
           }


                  

                    //Start Function Grenade
                    for (int i = 0; i < response.GrenadeCount; i++) {
                        if (!isGrenadeWarning)
                            continue;
                        if (response.Grenade[i].Location.z != 1.0f) {
                            if (response.Grenade[i].type == 1) {
                                sprintf(extra, OBFUSCATE("Grenade (%0.0f m)"),
                                        response.Grenade[i].Distance);
                                esp.DrawText(Color(255, 0, 0, 255), extra,
                                             Vec2(response.Grenade[i].Location.x,
                                                  response.Grenade[i].Location.y + 20), textsize);
                            } else if (response.Grenade[i].type == 2) {
                                sprintf(extra, OBFUSCATE("Molotov (%0.0f m)"),
                                        response.Grenade[i].Distance);
                                esp.DrawText(Color(255, 169, 0, 255), extra,
                                             Vec2(response.Grenade[i].Location.x,
                                                  response.Grenade[i].Location.y + 20), textsize);
                            } else if (response.Grenade[i].type == 3) {
                                sprintf(extra, OBFUSCATE("Stun (%0.0f m)"),
                                        response.Grenade[i].Distance);
                                esp.DrawText(Color(255, 255, 0, 255), extra,
                                             Vec2(response.Grenade[i].Location.x,
                                                  response.Grenade[i].Location.y + 20), textsize);
                            } else {
                                sprintf(extra, OBFUSCATE("Smoke (%0.0f m)"),
                                        response.Grenade[i].Distance);
                                esp.DrawText(Color(0, 255, 0, 255), extra,
                                             Vec2(response.Grenade[i].Location.x,
                                                  response.Grenade[i].Location.y + 20), textsize);
                            }
                        }

                        esp.DrawEnemyCountC(Color(0, 100, 255),
                                            Vec2(screenWidth / 2 - screenHeight / 4.8,
                                                 screenHeight / 7.0),
                                            Vec2(screenWidth / 2 + screenHeight / 4.8,
                                                 screenHeight / 5.5));
                        esp.DrawText(Color().White(), OBFUSCATE("Warning : Throwable"),
                                     Vec2(screenWidth / 2, screenHeight / 5.9), screenHeight / 35);
                        if (response.Grenade[i].Location.z != 1.0f) {
                            if (response.Grenade[i].type == 1)
                                esp.DrawText(Color(255, 0, 0, 255), "〇",
                                             Vec2(response.Grenade[i].Location.x,
                                                  response.Grenade[i].Location.y), textsize);
                            else if (response.Grenade[i].type == 2)
                                esp.DrawText(Color(255, 169, 0, 255), "〇",
                                             Vec2(response.Grenade[i].Location.x,
                                                  response.Grenade[i].Location.y), textsize);
                            else if (response.Grenade[i].type == 3)
                                esp.DrawText(Color(255, 255, 0, 255), "〇",
                                             Vec2(response.Grenade[i].Location.x,
                                                  response.Grenade[i].Location.y), textsize);
                            else
                                esp.DrawText(Color(0, 255, 0, 255), "〇",
                                             Vec2(response.Grenade[i].Location.x,
                                                  response.Grenade[i].Location.y), textsize);
                        }
                    } //End Function Grenade


                    //TODO ZONA DATA
                    for (int i = 0; i < response.ZoneCount; i++) {
                        if (response.Zones[i].Location.z != 1.0f) {
                            sprintf(extra, ("Rocket (%0.0f m)"), response.Zones[i].Distance);
                            esp.DrawText(Color(255, 0, 0, 255), extra,
                                         Vec2(response.Zones[i].Location.x,
                                              response.Zones[i].Location.y + 20), textsize);
                        }
                        esp.DrawText(Color(255, 0, 0, 255), "☄︎", Vec2(response.Zones[i].Location.x,
                                                                       response.Zones[i].Location.y),
                                     textsize);
                        esp.DrawEnemyCountC(Color(180, 0, 0),
                                            Vec2(screenWidth / 2 - screenHeight / 5,
                                                 screenHeight / 5.3),
                                            Vec2(screenWidth / 2 + screenHeight / 5,
                                                 screenHeight / 4.4));
                        esp.DrawText(Color().White(), OBFUSCATE("Warning : Red Zone"),
                                     Vec2(screenWidth / 2, screenHeight / 4.6), screenHeight / 35);
                    } // End Function Zone
                }
                //TODO : Draw Vehicle
                for (int i = 0; i < response.VehicleCount; i++) {
                    if (response.Vehicles[i].Location.z != 1.0f) {
                        esp.DrawVehicles(response.Vehicles[i].VehicleName,
                                         response.Vehicles[i].Distance,
                                         Vec2(response.Vehicles[i].Location.x,
                                              response.Vehicles[i].Location.y), screenHeight / 47);
                    }
                } //End Function

                //TODO : Draw Vehicle
                for (int i = 0; i < response.VehicleCount; i++) {
                    if (response.Vehicles[i].Location.z != 1.0f) {
                        esp.DrawVehicles(response.Vehicles[i].VehicleName,
                                         response.Vehicles[i].Distance,
                                         Vec2(response.Vehicles[i].Location.x,
                                              response.Vehicles[i].Location.y), screenHeight / 47);
                    }
                } //End Function


                //TODO : Draw Items
                for (int i = 0; i < response.ItemsCount; i++) {
                    if (response.Items[i].Location.z != 1.0f) {
                        esp.DrawItems(response.Items[i].ItemName, response.Items[i].Distance,
                                      Vec2(response.Items[i].Location.x, response.Items[i].Location.y),
                                      screenHeight / 50);
                    }
                } //End Function

                //TODO : Aimbot FOV
                if (options.openState == 0)//for Aimbot
                    esp.DrawCircle(Color(255,0,0), Vec2(screenWidth / 2, screenHeight / 2),
                                   options.aimingRange, 1.5);
            } 
            }//End Function
/*
        }
    }
}
*/

#endif // REPUBLIC_CHEAT_IMPORTANT_HACKS_H


