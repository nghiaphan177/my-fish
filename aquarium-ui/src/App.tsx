import React, { useState } from 'react';
import { Coins, Gem, Heart, Shell, Fish as FishIcon, Droplets, Store, ClipboardList } from 'lucide-react';
import { motion, AnimatePresence } from 'framer-motion';
import Fish from './components/Fish';
import type { FishProps } from './components/Fish';
import BubbleEffect from './components/BubbleEffect';
import Scenery from './components/Scenery';
import ShopModal from './components/ShopModal';
import QuestModal from './components/QuestModal';

export interface FoodParticle {
  id: number;
  x: number;
  y: number;
}

function App() {
  const userId = '11111111-1111-1111-1111-111111111111';
  const [fishes, setFishes] = useState<FishProps[]>([]);
  const [wallet, setWallet] = useState({ gold: 0, gem: 0, heart: 0, pearl: 0 });
  const [foods, setFoods] = useState<FoodParticle[]>([]);
  const [foodIdCounter, setFoodIdCounter] = useState(0);

  const [isShopOpen, setIsShopOpen] = useState(false);
  const [isQuestOpen, setIsQuestOpen] = useState(false);
  const [quests, setQuests] = useState<any[]>([]);

  const fetchDashboard = () => {
    fetch(`http://localhost:8080/api/v1/dashboard/${userId}`)
      .then(res => res.json())
      .then(data => {
        if (data.wallet) {
          setWallet({
            gold: data.wallet.gold || 0,
            gem: data.wallet.gem || 0,
            heart: data.wallet.heart || 0,
            pearl: data.wallet.pearl || 0
          });
        }
        if (data.fishes) {
          const mappedFishes = data.fishes.map((f: any) => ({
            id: f.id,
            tier: f.tier,
            color: f.tier === 3 ? '#FFD54F' : f.tier === 2 ? '#81D4FA' : '#FF8A80'
          }));
          setFishes(mappedFishes);
        }
        if (data.quests) {
          setQuests(data.quests);
        }
      })
      .catch(console.error);
  };

  React.useEffect(() => {
    fetchDashboard();
    const interval = setInterval(fetchDashboard, 10000);
    return () => clearInterval(interval);
  }, []);

  const spawnFood = () => {
    const surfaceY = window.innerHeight * 0.28;
    const newFoods = Array.from({ length: 3 }).map((_, i) => ({
      id: foodIdCounter + i,
      x: Math.random() * (window.innerWidth - 100) + 50,
      y: surfaceY + (Math.random() * 20 - 10) // Nổi trên mặt nước
    }));
    setFoodIdCounter(prev => prev + 3);
    setFoods(prev => [...prev, ...newFoods]);
  };

  const removeFood = (id: number) => {
    setFoods(prev => prev.filter(f => f.id !== id));
  };

  const handleCollectGold = async (fishId: string) => {
    try {
      const res = await fetch(`http://localhost:8080/api/v1/actions/collect-gold`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ userId })
      });
      if (res.ok) fetchDashboard();
    } catch (e) { console.error(e); }
  };

  const handleAction = async (actionType: string) => {
    try {
      if (actionType === 'FEED' || actionType === 'CLEAN') {
        const url = `http://localhost:8080/api/v1/actions/${actionType.toLowerCase()}`;
        const res = await fetch(url, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ userId })
        });
        const result = await res.json();
        if (res.ok) {
          fetchDashboard(); 
          if (actionType === 'FEED') {
            spawnFood();
          }
        } else {
          alert(`Lỗi: ${result}`);
        }
      } else if (actionType === 'SHOP') {
        setIsShopOpen(true);
      }
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="aquarium-container">
      <Scenery />
      <BubbleEffect />
      
      {/* HUD Container */}
      <div className="hud-container">
        <div className="hud-item">
          <Coins className="icon-gold" size={24} />
          <span>{wallet.gold.toLocaleString()}</span>
        </div>
        <div className="hud-item">
          <Gem className="icon-gem" size={24} />
          <span>{wallet.gem.toLocaleString()}</span>
        </div>
        <div className="hud-item">
          <Heart className="icon-heart" size={24} />
          <span>{wallet.heart.toLocaleString()}</span>
        </div>
        <div className="hud-item">
          <Shell className="icon-pearl" size={24} />
          <span>{wallet.pearl.toLocaleString()}</span>
        </div>
      </div>

      {/* Render Foods */}
      <AnimatePresence>
        {foods.map(food => (
          <motion.div
            key={food.id}
            className="food-particle"
            initial={{ x: food.x, y: -20, opacity: 0 }}
            animate={{ x: food.x, y: food.y, opacity: 1 }}
            exit={{ opacity: 0, scale: 0 }}
            transition={{ duration: 4, ease: "easeOut" }}
          />
        ))}
      </AnimatePresence>

      {/* Render Fishes */}
      {fishes.map((fish) => (
        <Fish key={fish.id} {...fish} foods={foods} onEat={removeFood} onCollectGold={handleCollectGold} />
      ))}

      {/* Action Bar */}
      <div className="action-bar">
        <div className="action-btn" onClick={() => handleAction('FEED')}>
          <FishIcon className="action-icon" />
          <span className="action-text">Cho Ăn</span>
        </div>
        <div className="action-btn" onClick={() => handleAction('CLEAN')}>
          <Droplets className="action-icon" />
          <span className="action-text">Dọn Bể</span>
        </div>
        <div className="action-btn" onClick={() => handleAction('SHOP')}>
          <Store className="action-icon" />
          <span className="action-text">Cửa Hàng</span>
        </div>
        <div className="action-btn" onClick={() => setIsQuestOpen(true)}>
          <ClipboardList className="action-icon" />
          <span className="action-text">Nhiệm Vụ</span>
        </div>
      </div>

      <ShopModal isOpen={isShopOpen} onClose={() => setIsShopOpen(false)} userId={userId} onSuccess={fetchDashboard} />
      <QuestModal isOpen={isQuestOpen} onClose={() => setIsQuestOpen(false)} quests={quests} />
    </div>
  );
}

export default App;
